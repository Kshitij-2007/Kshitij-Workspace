// Problem: Implement and demonstrate a binary search tree.

class Node{
    int Data;
    Node right;
    Node left;
    Node(int D){
        this.Data=D;
        left=null;
        right=null;
        
    } 


}
public class BST{
    Node root;
    Node insert(Node root,int key){
        if(root==null){
            return new Node(key);
        }
        if(key<root.Data){
            root.left=insert(root.left,key);
        }
        else if(key>root.Data){
            root.right=insert(root.right,key);
        }
        return root;
    }
    void inorder(Node root){
        if(root!=null){
            inorder(root.left);
            System.out.println(root.Data+" ");
            inorder(root.right);
        }
    }
    Boolean search(Node root,int key){
        if(root==null){
            return false;
        }
        if(root.Data==key){
            return true;

        }
        if(key<root.Data){
            return search(root.left, key);
        }
        else{
            return search(root.right,key);
        }

    }
    Node minvalue(Node root){
        while(root.left!=null){
            root=root.left;
        }
        return root;

    }
    Node delete(Node root,int key){
        if(root==null){
            return null;
        }
        if(key<root.Data){
            root.left=delete(root.left,key);
        }
        else if(key>root.Data){
            root.right=delete(root.right,key);
        }
        else{
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            // Node with two children
            Node temp = minvalue(root.right);
            root.Data = temp.Data;
            root.right = delete(root.right, temp.Data);

        }
        return root;
    }
    public static void main(String args[]){
         BST tree = new BST();

        tree.root = tree.insert(tree.root, 50);
        tree.root = tree.insert(tree.root, 30);
        tree.root = tree.insert(tree.root, 70);
        tree.root = tree.insert(tree.root, 20);
        tree.root = tree.insert(tree.root, 40);
        tree.root = tree.insert(tree.root, 60);
        tree.root = tree.insert(tree.root, 80);

        System.out.println("Inorder Traversal:");
        tree.inorder(tree.root);

        System.out.println("\n\nSearch 40: " + tree.search(tree.root, 40));

        tree.root = tree.delete(tree.root, 30);

        System.out.println("\nAfter deleting 30:");
        tree.inorder(tree.root);
    }
}