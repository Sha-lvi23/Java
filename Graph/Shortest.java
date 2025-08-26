import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

public class Shortest {
    public static int[] shortestPath(int[][] edges,int n,int m,int src){
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<m;i++){
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[1][0]);
        }
        int[] dist=new int[n];
        Arrays.fill(dist, (int) 1e9);
        dist[src]=0;

        Queue<Integer> q=new LinkedList<>();
        q.add(src);

        while(!q.isEmpty()){
            int node=q.peek();
            q.remove();
            for(int neighbor:adj.get(node)){
                if(dist[node]+1<dist[neighbor]){
                    dist[neighbor]=dist[node]+1;
                    q.add(neighbor);
                }
            }
        }
        for(int i=0;i<n;i++){
            if(dist[i]==(int) 1e9){
                dist[i]=-1;

            }
        }
        return dist;

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[][] edges=new int[m][2];
        for(int i=0;i<m;i++){
            edges[i][0]=sc.nextInt();
            edges[i][1]=sc.nextInt();
        }
        int src=sc.nextInt();
        int[] result = shortestPath(edges, n, m, src);
        for(int dist:result){
            System.out.print(dist + " ");
        }
        sc.close();
    }
}
