import java.util.*;

public class G_33_No_of_Ways_Arrive_Destination
{
    public static int countPaths(int n, int[][] roads) // LC 1976
    {
        int MOD = (int)1e9+7;
        ArrayList<ArrayList<long[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++)
        {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < roads.length; i++)
        {
            int u = roads[i][0];
            int v = roads[i][1];
            int wt = roads[i][2];

            adj.get(u).add(new long[] { v, wt });
            adj.get(v).add(new long[] { u, wt });
        }

        long distance[] = new long[n];
        Arrays.fill(distance, Long.MAX_VALUE);
        
        int ways[] = new int[n];
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        
        pq.add(new long[] { 0, 0 });
        distance[0] = 0;
        ways[0] = 1;

        while (!pq.isEmpty())
        {
            long dist = pq.peek()[0];
            int node = (int)pq.peek()[1];
            pq.remove();

            if (dist > distance[node])
            {
                continue;
            }

            for (long[] it : adj.get((int)node))
            {
                int adjNode = (int)it[0];
                long edgeW = it[1];

                if (dist + edgeW < distance[adjNode])
                {
                    distance[adjNode] = dist + edgeW;
                    pq.add(new long[] { distance[adjNode], adjNode });
                    ways[adjNode] = ways[node];
                } 
                else if (distance[adjNode] == (dist + edgeW))  //  Very Very Important 
                {
                    ways[adjNode] = (ways[adjNode] + ways[node]) % MOD;
                }
            }
        }
        return ways[n - 1];
    }

    public static void main(String[] args)
    {
        int n = 7;
        int[][] roads = new int[][] { { 0, 6, 7 }, { 0, 1, 2 }, { 1, 2, 3 }, { 1, 3, 3 }, { 6, 3, 3 }, { 3, 5, 1 },
                { 6, 5, 1 }, { 2, 5, 1 }, { 0, 4, 5 }, { 4, 6, 2 } };

        System.out.println(countPaths(n, roads));

    }
}
