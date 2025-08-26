import java.util.Scanner;
class Node{
    int data;
    Node left,right;
    Node(int key){
        this.data=key;
        left=right=null;
    }
}
public class Creation {
      static Scanner sc=null;
    public static void main(String args[]){
          sc=new Scanner(System.in);
       Node root= createTree();
    }


    static Node createTree(){
     Node root=null;
     System.out.println("Enter data: ");
     int data=sc.nextInt();
     if(data==-1) return null;
     root=new Node(data);
     System.out.println("Enter left for "+ data);
     root.left=createTree();
     System.out.println("Enter right for "+ data);
     root.right=createTree();
       return root;

    
}
}
