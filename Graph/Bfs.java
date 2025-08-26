
import java.util.*;
import java.util.LinkedList;


public class Bfs {
    public ArrayList<Integer> bfsOfGraph(int V,ArrayList<ArrayList<Integer>> adj){
        boolean[] visited=new boolean[V];
        ArrayList<Integer> bfs=new ArrayList<>();
        Queue<Integer> q=new LinkedList<>();
        visited[0]=true;
        q.add(0);
        while(!q.isEmpty()){
            int node=q.poll();
            bfs.add(node);
            for(int it:adj.get(node)){
                if(!visited[it]){
                    visited[it]=true;
                    q.add(it);
                }
            }
        }
        return bfs;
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
        Bfs bfs=new Bfs();
        ArrayList<Integer> bfsResult=bfs.bfsOfGraph(V,adj);
        for(int node:bfsResult){
            System.out.print(node+ " ");
        }
    
    }

    
}
