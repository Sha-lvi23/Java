import java.util.*;

class ShortestDAG {
    static class Pair {
        int first, second;
        Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    // Topological Sort using DFS
    static void topoSort(int node, ArrayList<ArrayList<Pair>> adj, int[] vis, Stack<Integer> st) {
        vis[node] = 1;
        for (int i = 0; i < adj.get(node).size(); i++) {
            int v = adj.get(node).get(i).first;
            if (vis[v] == 0) {
                topoSort(v, adj, vis, st);
            }
        }
        st.push(node);
    }

    static void shortestPath(int N, int M, int[][] edges, int src) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < N; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < M; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];
            adj.get(u).add(new Pair(v, wt));
        }

        int[] vis = new int[N];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < N; i++) {
            if (vis[i] == 0) {
                topoSort(i, adj, vis, st);
            }
        }

        int[] dist = new int[N];
        Arrays.fill(dist, (int) 1e9);
        dist[src] = 0;

        while (!st.isEmpty()) {
            int node = st.peek();
            st.pop();

            if (dist[node] != (int) 1e9) {
                for (int i = 0; i < adj.get(node).size(); i++) {
                    int v = adj.get(node).get(i).first;
                    int wt = adj.get(node).get(i).second;
                    if (dist[node] + wt < dist[v]) {
                        dist[v] = dist[node] + wt;
                    }
                }
            }
        }

        System.out.println("Shortest distances from node " + src + ":");
        for (int i = 0; i < N; i++) {
            if (dist[i] == (int) 1e9)
                System.out.print("INF ");
            else
                System.out.print(dist[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of nodes: ");
        int N = sc.nextInt();
        
        System.out.print("Enter number of edges: ");
        int M = sc.nextInt();

        int[][] edges = new int[M][3];
        System.out.println("Enter edges in format: u v wt");
        for (int i = 0; i < M; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
            edges[i][2] = sc.nextInt();
        }

        System.out.print("Enter source node: ");
        int src = sc.nextInt();

        shortestPath(N, M, edges, src);
    }
}
