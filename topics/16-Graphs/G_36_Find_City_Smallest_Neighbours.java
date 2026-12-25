import java.util.*;

public class G_36_Find_City_Smallest_Neighbours // LC 1334
{
    public static int findTheCity(int n, int[][] edges, int distanceThreshold)
    {
        int matrix[][] = new int[n][n];

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                matrix[i][j] = (int) (1e9);
            }
        }
        for (int[] is : edges)
        {
            int i = is[0];
            int j = is[1];
            int wt = is[2];

            matrix[i][j] = wt;
            matrix[j][i] = wt;
        }

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (i == j)
                {
                    matrix[i][j] = 0;
                }
            }
        }

        for (int k = 0; k < n; k++)
        {
            for (int i = 0; i < n; i++)
            {
                for (int j = 0; j < n; j++)
                {
                    matrix[i][j] = Math.min(matrix[i][j], matrix[i][k] + matrix[k][j]);
                }
            }
        }

        int temp[] = new int[n];

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (i == j)
                    continue;

                if (matrix[i][j] <= distanceThreshold)
                {
                    temp[i]++;
                }
            }
        }

        int ans = -1;
        int min = Integer.MAX_VALUE;

        for (int i = n - 1; i >= 0; i--)
        {
            if (temp[i] < min)
            {
                min = temp[i];
                ans = i;
            }
        }

        return ans;
    }

    public static int findTheCity_dijkstra(int n, int[][] edges, int distanceThreshold)
    {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++)
        {
            adj.add(new ArrayList<>());
        }

        for (int[] it : edges)
        {
            int u = it[0];
            int v = it[1];
            int wt = it[2];

            adj.get(u).add(new int[]{v, wt});
            adj.get(v).add(new int[]{u, wt});
        }

        int ans = -1;
        int min = Integer.MAX_VALUE;

        for (int src = 0; src < n; src++)
        {
            int dist[] = new int[n];
            Arrays.fill(dist, (int) 1e9);

            dist[src] = 0;

            PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[1], b[1])
            );

            pq.add(new int[]{src, 0});

            while (!pq.isEmpty())
            {
                int it[] = pq.poll();

                int node = it[0];
                int dis = it[1];

                if (dis > dist[node])
                    continue;

                for (int[] edge : adj.get(node))
                {
                    int adjNode = edge[0];
                    int wt = edge[1];

                    if (dis + wt < dist[adjNode])
                    {
                        dist[adjNode] = dis + wt;
                        pq.add(new int[]{adjNode, dist[adjNode]});
                    }
                }
            }

            int count = 0;

            for (int i = 0; i < n; i++)
            {
                if (i != src && dist[i] <= distanceThreshold)
                {
                    count++;
                }
            }

            if (count <= min)
            {
                min = count;
                ans = src;
            }
        }

        return ans;
    }

    public static void main(String[] args)
    {
        int n = 4;
        int[][] edges = new int[][] { { 0, 1, 3 }, { 1, 2, 1 }, { 1, 3, 4 }, { 2, 3, 1 } };
        int distanceThreshold = 4;

        System.out.println(findTheCity(n, edges, distanceThreshold));
        System.out.println(findTheCity_dijkstra(n, edges, distanceThreshold));
    }
}


