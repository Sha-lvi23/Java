import java.util.Scanner;
class Node{
    int data;
    Node left,right;
    public Node(int data){
        this.data=data;
        left=right=null;
    }
}

public class Tree {
    Node root;
    public Node insertNode(Scanner sc){
        int value=sc.nextInt();
        if(value==-1){
            return null;
        }
        Node newNode=new Node(value);
        newNode.left=insertNode(sc);
        newNode.right=insertNode(sc);
        return newNode;
    }
    public void inorderTraversal(Node node){
        if(node!=null){
            inorderTraversal(node.left);
            System.out.println(node.data+" ");
             inorderTraversal(node.right);
        }
    }
    public void preorderTraversal(Node node){
        if(node!=null){
            System.out.println(node.data+" ");
            preorderTraversal(node.left);
            preorderTraversal(node.right);
        }
    }

   
     public static void main(String args[]){
          Scanner sc=new Scanner(System.in);    
          Tree tree=new Tree();
            System.out.println("Enter the number of nodes: ");
            tree.root=tree.insertNode(sc);
            sc.close();
            System.out.println("Inorder Traversal: ");
            tree.inorderTraversal(tree.root);
            System.out.println("Preorder Traversal: ");
            tree.preorderTraversal(tree.root);
           sc.close();
    }
           
   


}
