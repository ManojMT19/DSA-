import java.util.*;

public class G_27_Dijkstra
{
    /*
     * this is not applicable for negative weight n negative cycle
     */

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

    public static int[] dijkstra(int v, ArrayList<ArrayList<int[]>> adj, int src)
    {
        PriorityQueue<Pair> pq = new PriorityQueue<Pair>((x, y) -> Integer.compare(x.distance, y.distance));

        // PriorityQueue<Integer> pq = new PriorityQueue<>(); // Min Heap
        // PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        // // Max Heap
        // PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0],
        // a[0])); // Max Heap based on x

        int dist[] = new int[v];

        for (int i = 0; i < v; i++)
        {
            dist[i] = (int) 1e9;
        }

        dist[src] = 0;

        pq.add(new Pair(0, src));

        while (pq.size() != 0)
        {
            int dis = pq.peek().distance;
            int node = pq.peek().node;
            pq.remove();

            if (dis > dist[node]) //  lazy deletion method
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
                }
            }
        }
        return dist;

        // TC = O(E log V)          // without lazy deletion
        // TC = O((V + E) log V)    // with lazy deletion
        // SC = O(V + E)
    }

    public static void main(String[] args)
    {
        int v = 5;
        int src = 0;

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < v; i++)
        {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(new int[] { 1, 2 });
        adj.get(0).add(new int[] { 2, 4 });

        adj.get(1).add(new int[] { 2, 1 });
        adj.get(1).add(new int[] { 3, 7 });

        adj.get(2).add(new int[] { 4, 3 });

        adj.get(3).add(new int[] { 4, 1 });

        int ans[] = dijkstra(v, adj, src);

        for (int i : ans)
        {
            System.out.print(i + " ");
        }
    }
}
