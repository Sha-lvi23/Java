import java.util.*;

    class BinaryTree{
class Node{
    int data;
    Node left,right;
    public Node(int key){
        this.data=data;
        left=right=null;

    }
}

    Node root;
     public Node insert(Node root,int data,Scanner sc){
        if(root==null){
            return new Node(data);

        }
        System.out.println("Enter direction (L for left , R for right) of" +root.data+"to insert " + data+": " );
        char direction=sc.next().charAt(0);
        if(direction=='L' || direction=='l'){
            root.left=insert(root.left,data,sc);
} else if(direction=='R' || direction=='r'){
    root.right=insert(root.right,data,sc);
}
return root;

     }
     public void inorder(Node root){
        if(root!=null){
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right );       
        }
     }
    
     public class binaryTree {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        BinaryTree tree=new BinaryTree();
        System.out.println("Enter the number of nodes: ");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.println("Enter data: ");
           int value=sc.nextInt();
             tree.root=tree.insert(tree.root,value,sc);
        }
        System.out.println("Inorder Traversal of the tree: ");
        tree.inorder(tree.root);
        sc.close();
    }
}
}