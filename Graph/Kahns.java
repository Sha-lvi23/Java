import java.util.*;
import java.util.LinkedList;
public class Kahns {
    /**
     * @param V
     * @param adj
     * @return
     */
    static int[] topoSort(int V,ArrayList<ArrayList<Integer>> adj){
        int[] indegree=new int[V];
        for(int i=0;i<V;i++){
            for(int it:adj.get(i)){
                indegree[it]++;

            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<V;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
            int[] topo=new int[V];
            int i=0;
            while(!q.isEmpty()){
                int node=q.peek();
                q.remove();
                topo[i++]=node;

                for(int it:adj.get(node)){
                    indegree[it]--;
                    if(indegree[it]==0){
                        q.add(it);
                    }
                }
            }
            return topo;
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
        System.out.println("Enter edges in the form u v (u -> v):");
        for (int i = 0; i < E; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v); // directed edge from u to v
        }

        int[] topoOrder = topoSort(V, adj);

        System.out.println("Topological Sort Order:");
        for (int node : topoOrder) {
            System.out.print(node + " ");
    }
}
}
