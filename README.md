# Kshitij's CS Workspace

A collection of learning exercises and experiments in Java data structures and algorithms, machine learning, computer vision, generative AI, and edge-oriented inference. These are works in progress; the repository is a learning workspace rather than a single application.

## Featured experiments

| Project | What it explores | Starting point |
| --- | --- | --- |
| Sparse federated continual learning | A CIFAR-10 experiment combining simulated federated clients, sparse neural networks, sequential tasks, and edge-model export. | [task.ipynb](task.ipynb) |
| CNN from scratch | Loads and preprocesses MNIST, then explores convolutional neural-network components with NumPy. | [CNN2.ipynb](CNN2.ipynb) |
| Retrieval-augmented generation | Uses Word2Vec document embeddings and cosine similarity to retrieve context for a Gemini response with a validated JSON schema. | [RAG.py](RAG.py) |
| Structured GenAI responses | Prompts Gemini for a JSON response and validates it with Pydantic. | [Gen AI Engineering.py](Gen%20AI%20Engineering.py) |
| LLM chat example | Sends a user prompt to an OpenAI chat model. | [Gen AI .py](Gen%20AI%20.py) |
| Computer vision | Experiments with detecting circles in video frames using OpenCV. | [opencv.py](opencv.py) |
| Rain prediction | Explores preprocessing and logistic regression on a weather dataset; includes an earlier and a revised notebook. | [original](logistic%20regression%20%281%29.ipynb) · [revised](logistic_regression_fixed.ipynb) |

`Datapreprocessing.py` is currently empty and reserved for future work.

### Sparse federated continual learning

The [notebook](task.ipynb) divides CIFAR-10 into two sets of classes and simulates training across 10 clients. It explores a CNN with sparse weights, weighted federated averaging, elastic weight consolidation, and task-specific evaluation. It also includes ONNX and TorchScript export and an ONNX Runtime inference demo. This is an experimental simulation; edge-device performance and communication savings should be measured before making deployment or performance claims.

The notebook downloads CIFAR-10 and uses PyTorch, torchvision, NumPy, matplotlib, ONNX, and ONNX Runtime. Run cells in order in Jupyter or Colab; training can take significant time. The final download cell is Colab-specific. Outputs and accuracy depend on the environment and run.

## Java DSA practice

The [DSA](DSA/) directory groups exercises by topic, including arrays, strings, binary search, recursion, hashing, backtracking, greedy algorithms, dynamic programming, graphs, and trees. These are practice solutions and may still contain unfinished cases or bugs.

For example, with a JDK installed, run the two-sum exercise from the repository root:

```sh
javac "DSA/Hashmap and Hashset/twosum.java"
java -cp "DSA/Hashmap and Hashset" twosum
```

Each exercise is generally run separately; some classes share names across directories.

## Running the Python experiments

Use Python and a virtual environment, then install the libraries imported by the specific file or notebook. Dependencies vary by experiment and are not yet pinned in a requirements file. Open notebooks with Jupyter or Colab and run their cells in order.

- The Gemini examples require `google-genai`, Pydantic, and configured Gemini credentials. The RAG example also uses NumPy, NLTK, and gensim, and downloads NLTK tokenizer data.
- The OpenAI example requires the `openai` package and a valid API key; replace the placeholder locally and never commit real credentials.
- The OpenCV script requires OpenCV, NumPy, a graphical display, and a local video path. Change the hard-coded path to a video on your machine.
- The rain-prediction notebooks require their weather CSV and scientific Python libraries; update the local CSV path before running. The dataset is not included.
- The MNIST notebook downloads its dataset and uses NumPy and matplotlib.

## Status

These projects are being developed for learning and exploration. Paths, dependency versions, reproducibility, tests, and documentation can be improved as individual experiments mature into standalone projects.
