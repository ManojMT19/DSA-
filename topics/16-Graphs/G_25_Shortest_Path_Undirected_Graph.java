import java.util.*;

public class G_25_Shortest_Path_Undirected_Graph // for unit weights
{
    public static int[] shortest_Path(int edges[][], int n, int m, int src)
    {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++)
        {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++)
        {
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }

        int dist[] = new int[n];

        for (int i = 0; i < n; i++)
        {
            dist[i] = (int) 1e9;
        }

        dist[src] = 0;

        Queue<Integer> q = new LinkedList<>();

        q.add(src);

        while (!q.isEmpty())
        {
            int node = q.poll();

            for (Integer it : adj.get(node))
            {
                if (dist[node] + 1 < dist[it])  // for unit weights 
                {
                    dist[it] = dist[node] + 1;
                    q.add(it);
                }
            }
        }

        for (int i = 0; i < n; i++)
        {
            if (dist[i] == 1e9)
                dist[i] = -1;
        }

        return dist;

        // TC  n  SC same as BFS
        // TC = O(V + E)
        // SC = O(V + E)
    }

    public static void main(String[] args)
    {
        int n = 9;
        int m = 10;
        int src = 0;

        int edges[][] = { { 0, 1 }, { 0, 3 }, { 1, 2 }, { 1, 4 }, { 2, 5 }, { 3, 4 }, { 3, 6 }, { 4, 5 }, { 6, 7 },
                { 7, 8 } };

        System.out.println(Arrays.toString(shortest_Path(edges, n, m, src)));
    }
}
