import java.util.ArrayList;
import java.util.Stack;

public class G_24_Shortest_Dist_from_Source
{
    public static void topoSort(int node, int visited[], Stack<Integer> st, ArrayList<ArrayList<int[]>> adj)
    {
        visited[node] = 1;
        for (int i = 0; i < adj.get(node).size(); i++)
        {
            int v = adj.get(node).get(i)[0];
            if (visited[v] == 0)
            {
                topoSort(v, visited, st, adj);
            }
        }
        st.push(node);
    }

    public static int[] shortestPath(int n, int m, int edges[][])
    {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++)
        {
            ArrayList<int[]> temp = new ArrayList<int[]>();
            adj.add(temp);
        }

        for (int i = 0; i < m; i++)
        {
            int u = edges[i][0];
            int v = edges[i][1];

            int wt = edges[i][2];

            adj.get(u).add(new int[] { v, wt });
        }

        int vis[] = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++)
        {
            if (vis[i] == 0)
            {
                topoSort(i, vis, st, adj);
            }
        }

        int dist[] = new int[n];
        for (int i = 0; i < n; i++)
        {
            dist[i] = (int) (1e9);
        }

        dist[0] = 0; // here we considered 0 as source node

        while (!st.isEmpty())
        {
            int node = st.pop();
            if (dist[node] == (int) (1e9))
                continue;

            for (int i = 0; i < adj.get(node).size(); i++)
            {
                int v = adj.get(node).get(i)[0];
                int wt = adj.get(node).get(i)[1];

                if (dist[node] + wt < dist[v])
                {
                    dist[v] = wt + dist[node];
                }
            }
        }

        for (int i = 0; i < n; i++)
        {
            if (dist[i] == (int) 1e9)
                dist[i] = -1;
        }

        return dist;
    }

    public static void main(String[] args)
    {
        int n = 7;
        int m = 8;

        int edges[][] = { { 0, 1, 2 }, { 0, 4, 1 }, { 1, 2, 3 }, { 4, 2, 2 }, { 4, 5, 4 }, { 2, 3, 6 }, { 5, 3, 1 },
                { 6, 5, 2 } };

        int r[] = shortestPath(n, m, edges);

        for (int i : r) {
            System.out.print(i+" ");
        }
    }

}
