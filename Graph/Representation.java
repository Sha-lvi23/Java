
import java.util.*;

public class Representation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of vertices: ");
        int n=sc.nextInt();
        System.out.println("Enter number of edges: ");
        int m=sc.nextInt();
        int[][] adj=new int[n+1][n+1];
        System.out.println("Enter edges (u v): ");
        for(int i=0;i<m;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();
            adj[u][v]=1;
            adj[v][u]=1;
        }
            System.out.println("Adjancy matrix: ");
            for(int i=1;i<=n;i++){
                for(int j=1;j<=n;j++){
                    System.out.print(adj[i][j] + " ");
                }
                System.out.println();
            }
            sc.close();
        }
      

    }
    

