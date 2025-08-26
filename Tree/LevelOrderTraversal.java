import java.util.*;
import java.util.LinkedList;
class BinaryTree{
    static class Node{
        int data;
        Node left,right;
        public Node(int key){
            this.data=key;
            left=right=null;
        }
}     
Node root;
public void insert(int data){
    Queue<Node> queue=new LinkedList<>();
    Node newNode=new Node(data);
    if(root==null){
        root=newNode;
        return;
    }
    queue.add(root);
    while(!queue.isEmpty()){
        Node temp=queue.poll();
        if(temp.left==null){
            temp.left=newNode;
            break;
        }else{
            queue.add(temp.left);
        }
        if(temp.right==null){
            temp.right=newNode;
            break;
        }else{
            queue.add(temp.right);
        }
    }

}
public List<List<Integer>> levelOrder(Node root){
    List<List<Integer>> finalAns=new ArrayList<>();
    if(root==null) return finalAns;
    Queue<Node> queue=new LinkedList<>();
    queue.add(root);
    while(!queue.isEmpty()){
        int level=queue.size();
        
        List<Integer> subLevels=new ArrayList<>();
        

        for(int i=0;i<level;i++){
            Node temp=queue.poll();
           
        subLevels.add(temp.data);
        if(temp.left!=null) queue.add(temp.left);
        if(temp.right!=null) queue.add(temp.right);
       
    }
    finalAns.add(subLevels);
    }
    return finalAns;
    
}
}

public class LevelOrderTraversal {
    public static void mian(String args[]){
        Scanner sc=new Scanner(System.in);
        BinaryTree tree=new BinaryTree();
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            int value=sc.nextInt();
            tree.insert(value);
        }
        List<List<Integer>> res=tree.levelOrder(tree.root);
        for(List<Integer> level:res){
            System.out.println(level);
        }
        sc.close();
    }

    
}
