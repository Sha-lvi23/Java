
import java.util.*;

public class GraphList {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number pof vertices: ");
                int n=sc.nextInt();
        System.out.println("Enter number of edges: ");
        int m=sc.nextInt();
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        System.out.println("Enetr edges (u v):");
        for(int i=0;i<m;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        System.out.println("Adjacency List:");
        for(int i=1;i<=n;i++){
            System.out.print(i + ": ");
            for(int neighbor: adj.get(i)){
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }

sc.close();

    }
}
