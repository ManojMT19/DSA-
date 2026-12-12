import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

public class G_28_Print_Shortest_Path
{
    static class Pair
    {
        int distance;
        int node;

        Pair(int distance, int node)
        {
            this.distance = distance;
            this.node = node;
        }
    }

    public static ArrayList<Integer> dijkstra(int v, ArrayList<ArrayList<int[]>> adj, int src)
    {
        PriorityQueue<Pair> pq = new PriorityQueue<Pair>((x, y) -> Integer.compare(x.distance, y.distance));

        // PriorityQueue<Integer> pq = new PriorityQueue<>(); // Min Heap
        // PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        // // Max Heap
        // PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0],
        // a[0])); // Max Heap based on x

        int dist[] = new int[v+1];

        for (int i = 1; i <= v; i++)
        {
            dist[i] = (int) 1e9;
        }

        dist[src] = 0;

        int parent[] = new int[v + 1];
        for (int i = 1; i <= v; i++)
        {
            parent[i] = i;
        }

        pq.add(new Pair(0, src));

        while (pq.size() != 0)
        {
            int dis = pq.peek().distance;
            int node = pq.peek().node;
            pq.remove();

            if (dis > dist[node])
            {
                continue;
            }

            for (int i = 0; i < adj.get(node).size(); i++)
            {
                int adjNode = adj.get(node).get(i)[0];
                int edgeWeight = adj.get(node).get(i)[1];

                if (dis + edgeWeight < dist[adjNode])
                {
                    dist[adjNode] = dis + edgeWeight;
                    pq.add(new Pair(dist[adjNode], adjNode));
                    parent[adjNode] = node;
                }
            }
        }

        int dest = v;
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(v);
        while (dest != src)
        {
            dest = parent[dest];
            ans.add(dest);
        }

        Collections.reverse(ans);

        return ans;

        // TC = O(E log V) // without lazy deletion
        // TC = O((V + E) log V) // with lazy deletion
        // SC = O(V + E)
    }

    public static void main(String[] args)
    {
        int n = 5;
        int src = 1;
        int[][] edges = { { 1, 2, 2 }, { 2, 5, 5 }, { 2, 3, 4 }, { 1, 4, 1 }, { 4, 3, 3 }, { 3, 5, 1 } };

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++)
        {
            adj.add(new ArrayList<>());
        }

        for (int edge[] : edges)
        {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            adj.get(u).add(new int[] { v, wt });
            adj.get(v).add(new int[] { u, wt });
        }

        System.out.println(dijkstra(n, adj, src));

        
    }
}
