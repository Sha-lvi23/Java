
import java.util.*;
public class Dfs {


    private void dfs(int node,ArrayList<ArrayList<Integer>> adj,boolean[] visited,ArrayList<Integer> ls){
        visited[node]=true;
        ls.add(node);
        for(int it:adj.get(node)){
            if(!visited[it]){
                  dfs(it,adj,visited,ls);
            }
        }
    }
    public ArrayList<Integer> dfsOfGraph(int V,ArrayList<ArrayList<Integer>> adj){
        boolean[] visited=new boolean[V];
        ArrayList<Integer> ls=new ArrayList<>();
        int start=0;
        dfs(start,adj,visited,ls);
        return ls;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int V=sc.nextInt();
        int E=sc.nextInt();
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<E;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        Dfs dfs=new Dfs();
        ArrayList<Integer> dfsResult=dfs.dfsOfGraph(V,adj);
        for(int node:dfsResult){
            System.out.print(node + " ");
        }
    }
}
