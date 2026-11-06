// Problem: Construct a binary tree using node references.


    class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            left=null;
            right=null;

        }

    }
public  class Binarytree{
    public static void main(String args[]){
        Node root=new Node(20);
        root.left=new Node(10);
        root.right=new Node(30);
        root.left.left=new Node(15);
        root.left.right=new Node(25);
        root.right.left=new Node(50);
        root.right.right=new Node(45);
    }
}
