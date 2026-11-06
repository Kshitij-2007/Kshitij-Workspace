# Small retrieval-augmented generation experiment using a fixed document corpus.
# Configure Gemini credentials and install the imported NLP libraries first.
from google import genai
from pydantic import BaseModel
from typing import Literal, List
from pydantic import ValidationError
import numpy as np
import json
import time
import logging
import nltk
from gensim.models import Word2Vec
from nltk.tokenize import word_tokenize

# logging
logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s | %(levelname)s | %(message)s")
# adding schema
class Schema(BaseModel):
    topic: str
    answer: List[str]
    validity: Literal["high", "medium", "low"]

client = genai.Client()
# document
documents = [
    "A trainee parachutist must complete five successful static-line jumps to graduate.",
    "The Indian Army Parachute Training School is located in Agra.",
    "Retrieval Augmented Generation reduces hallucinations by grounding answers in retrieved documents.",
    "RAG retrieves relevant information before generating a response."
]
# tokenizer download
import nltk# natural language toolkit
nltk.download('punkt')# used to make tokens of words
nltk.download('punkt_tab')

# token making
tokenized_docs = [word_tokenize(doc.lower()) for doc in documents]#used to take the words/text in list and convert into a list then doc.lower changes it into lower case 

w2v_model = Word2Vec(
    sentences=tokenized_docs,
    vector_size=100,
    window=5,
    min_count=1,
    workers=4
)
# this is training model of wordtovec where every token is given 100 d vector and widow size is for window contect ot be for 5 words only,mincount tells no to take those word which are less than 1 in freq
# workers tell no of core working on the task 
def embed_document(text):
    # Average known word vectors; unseen words do not contribute to the embedding.
    tokens = word_tokenize(text.lower())
    vectors = []
#the words are tokenised into vectors 
    for word in tokens:
        if word in w2v_model.wv:
            vectors.append(w2v_model.wv[word])
#if vector is there for the word it is appended
    if not vectors:
        return np.zeros(w2v_model.vector_size)
# if not 0 is assigned to it 
    return np.mean(vectors, axis=0)
# Takes the mean of all word vectors to create a single vector representing the entire document.
# embed all documents
doc_embeddings = np.array([embed_document(doc) for doc in documents])

# semantic search
def cosine_similarity(a, b):
    return np.dot(a, b) / (np.linalg.norm(a) * np.linalg.norm(b))# each word is given angle in vector base .cosine simmilarity finds the angle if 0 means non similar  1 means similar   else -1 mean opposite
# input
input_user = input("You: ")
logging.info("User input received")
# retrieval
query_embedding = embed_document(input_user)# the user input is being convertedinto embedings to be vectorised
scores = [cosine_similarity(query_embedding, d) for d in doc_embeddings]#the score for similarity is being found
k = 2#retrieving top 2 most relevant documents
top_k_indices = np.argsort(scores)[-k:][::-1]#Returns indices that would sort the list ascending
retrieved_docs = [documents[i] for i in top_k_indices]#Uses indices to fetch the original text documents
context = "\n".join(retrieved_docs)#Joins retrieved documents into one text block
logging.info("Retrieved %d relevant documents", k)
# prompt structuring
prompt = f"""
You are an assistant.

Use ONLY the information provided in the context below.
If the answer is not present, say you don't know.

Give a step-by-step numbered answer.

Context:
{context}

Question:
{input_user}

Return the response strictly in JSON format.
"""
# generation with retries
for attempt in range(3):
    logging.info("Attempt %d started", attempt + 1)
    try:
        response = client.models.generate_content(
            model="gemini-2.5-flash",
            contents=prompt,
            config={
                "response_mime_type": "application/json",
                "response_schema": Schema
            }
        )

        if not response.text:
            logging.warning("Empty response from model")
            raise ValueError("Empty response")

        raw_json = json.loads(response.text)
        validated = Schema(**raw_json)

        logging.info("Schema validation successful")
        print("\nValidated Output:")
        print(validated)

        break

    except (json.JSONDecodeError, ValidationError, ValueError) as e:
        logging.error("Attempt %d failed: %s", attempt + 1, e)
        time.sleep(2)
