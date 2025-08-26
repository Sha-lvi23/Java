import java.util.*;
 class BinaryTree{
static class Node{
    int data;
    Node left,right;
    public Node(int data){
        this.data=data;
        left=right=null;

    }
}

    Node root;
     public void insert(int data,Scanner sc){
        if(root==null){
           root=new Node(data);
           return ;

        }
        Queue<Node> queue=new java.util.LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            Node temp=queue.poll();
            System.out.println("Enter direction of "+temp.data+"to insert"+data+":");
            char direction=sc.next().charAt(0);
            if(direction=='L' || direction=='l'){
                if(temp.left==null){
                    temp.left=new Node(data);
                    break;
                }else queue.add(temp.left);
            }else{
                if(temp.right==null){
                    temp.right=new Node(data);
                    break;
                }else{
                    queue.add(temp.right);
                }
            }
        }

     }
     public List<Integer> inorder(Node root){
       List<Integer> res=new ArrayList<>();
       Stack<Node> stack=new Stack<>();
       Node curr=root;
       while(curr!=null || !stack.isEmpty()){
        while(curr!=null){
            stack.add(curr);
            curr=curr.left;
        }
        curr=stack.pop();
        res.add(curr.data);
        curr=curr.right;
       }
       return res;
     }
     public List<Integer> preorderTraversal(Node root){
        List<Integer> res=new ArrayList<>();
        if(root==null) return res;
        Stack<Node> stack=new Stack<>();
        stack.push(root);
        while(!stack.isEmpty()){
            Node node=stack.pop();
            res.add(node.data);
            if(node.right!=null) stack.push(node.right);
            if(node.left!=null) stack.push(node.left);
        }
        return res;
     }
     public List<Integer> postorderTraversal(Node root){
        List<Integer> res=new ArrayList<>();
        if(root==null) return res;
        Stack<Node> stack=new Stack<>();
        Node lastvisited=null;
        while(!stack.isEmpty() || root!=null){
            if(root!=null){
                stack.push(root);
                root=root.left;
            }else{
                Node peekNode=stack.peek();
                if(peekNode.right!=null && lastvisited!=peekNode.right){
                    root=peekNode.right;
                }else{
                    res.add(peekNode.data);
                    lastvisited=stack.pop();
                }
            }
        }
        return res;

     }
    }
    
     public class BinaryTreeMain {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        BinaryTree tree=new BinaryTree();
        System.out.println("Enter the number of nodes: ");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.println("Enter data: ");
           int value=sc.nextInt();
             tree.insert(value,sc);
        }
        System.out.println("Inorder Traversal of the tree: ");
        List<Integer> inorder=tree.inorder(tree.root);
        System.out.println();
        System.out.println("preorder traversal: ");
        List<Integer> preorder=tree.preorderTraversal(tree.root);
        System.out.println(preorder);
        System.out.println("Postorder Traversal of the tree: ");
        List<Integer> postorder = tree.postorderTraversal(tree.root);
        System.out.println(postorder);
        
        sc.close();

    }
}
