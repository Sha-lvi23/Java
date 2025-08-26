import java.util.*;

public class TopoSort {
    private static void dfs(int node,int[] vis,Stack<Integer> st,ArrayList<ArrayList<Integer>> adj){
        vis[node]=1;
        for(int it:adj.get(node)){
            if(vis[it]==0){
                dfs(it,vis,st,adj);
            }
        }
        st.push(node);
    }
    public static int[] topoSort(int V,ArrayList<ArrayList<Integer>> adj){
       int[] vis=new int[V];
       Stack<Integer> st=new Stack<>();
       for(int i=0;i<V;i++){
        if(vis[i]==0){
            dfs(i,vis,st,adj);
        }
       }
         int[] ans =new int[V];
         int i=0;
         while(!st.isEmpty()){
                    ans[i++]=st.pop();
         }
         return ans;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of vertices (V): ");

        int V=sc.nextInt();
        System.out.print("Enter number of edges (E): ");
        int E=sc.nextInt();

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        System.out.println("Enter edges in the form u v(u -> v): ");
        for(int i=0;i<E;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();
            adj.get(u).add(v);
        }
        int[] topoOrder=topoSort(V, adj);
        System.out.println("TopoLogical sort order: ");
        for(int node: topoOrder){
             System.out.print(node + " ");
        }
    }
}
