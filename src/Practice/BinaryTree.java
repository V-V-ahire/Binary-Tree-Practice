package Practice;


import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree {

 public static class Node{
        int val;
        Node left;
        Node right;

        Node(int val){
            this.val = val;
        }
    }

    public static void display(Node root){
     if(root==null) return;

     System.out.print(root.val+" ");
     display(root.left);
     display(root.right);

    }

    // Inorder

    public static void inorder(Node root){
     if(root==null) return;
     inorder(root.left);
     System.out.print(root.val+" ");
     inorder(root.right);
    }
    public static void postorder(Node root){
        if(root==null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");

    }
    public static int size(Node root){
     if(root==null) return 0;

     return 1 + size(root.left) + size(root.right);
    }
    public static int max(Node root){
     if(root==null) return Integer.MIN_VALUE;

     return Math.max(root.val , Math.max(max(root.left),max(root.right)));
    }
    public static int min(Node root){
        if(root==null) return Integer.MAX_VALUE;

        return Math.min(root.val , Math.min(min(root.left),min(root.right)));
    }
    public static int levels(Node root){
     if(root==null) return 0;

     return 1 + Math.max(levels(root.left), levels(root.right));
    }
    public static int height(Node root){
     if(root.left==null || root.right==null) return 1;

     return 1 + Math.max(height(root.left), height(root.right));
    }

    public static void levelordertraversal(Node root){
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node temp  = q.remove();
            if(temp.left!=null) q.add(temp.left);
            if(temp.right!=null) q.add(temp.right);
            System.out.println(temp.val);
        }
    }
    public static void main(String[] args) {
        Node root = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        Node f = new Node(60);

        root.left = b;
        root.right = c;
        b.left = d;
        b.right = e;
        e.left = f;
        display(root);
        System.out.println();
        levelordertraversal(root);

    }
}
