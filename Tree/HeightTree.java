import java.util.*;
import java.util.LinkedList;
class TreeNode{
    int data;
    TreeNode left,right;
    public TreeNode (int data){
        this.data=data;
        left=right=null;
    }
}
class HeightTreeSolution{
    public int maxDepth(TreeNode root){
        if(root==null)  return 0;
        int lh=maxDepth(root.left);
        int rh=maxDepth(root.right);
        return 1+Math.max(lh,rh);
    
}
}

public class HeightTree{
    public static TreeNode buildTree(Scanner sc){
        if(!sc.hasNext()) return null;
        String val=sc.next();
        if(val.equals("null")) return null;
        TreeNode root=new TreeNode(Integer.parseInt(val));
        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty() && sc.hasNext()){
            TreeNode current=queue.poll();

            // You can add logic here to build the tree if needed
        }
        return root;
    }
}