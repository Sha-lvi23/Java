import java.util.*;
import java.util.LinkedList;
class Solution {

    // Function to detect cycle using Kahn's Algorithm
    public static boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] indegree = new int[V];

        // Step 1: Compute in-degree of all nodes
        for (int i = 0; i < V; i++) {
            for (int it : adj.get(i)) {
                indegree[it]++;
            }
        }

        // Step 2: Add all nodes with in-degree 0 to the queue
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        // Step 3: BFS traversal
        int cnt = 0; // Count of visited nodes
        while (!q.isEmpty()) {
            int node = q.peek();
            q.remove();
            cnt++;

            for (int it : adj.get(node)) {
                indegree[it]--;
                if (indegree[it] == 0) {
                    q.add(it);
                }
            }
        }

        // Step 4: If count of visited nodes != total nodes, cycle exists
        return cnt != V;
    }

    // Main method with Scanner input
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices (V): ");
        int V = sc.nextInt();

        System.out.print("Enter number of edges (E): ");
        int E = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        System.out.println("Enter edges in the form u v (u -> v):");
        for (int i = 0; i < E; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
        }

        boolean hasCycle = isCyclic(V, adj);
        if (hasCycle) {
            System.out.println("Graph contains a cycle.");
        } else {
            System.out.println("Graph does NOT contain a cycle.");
        }
    }
}
