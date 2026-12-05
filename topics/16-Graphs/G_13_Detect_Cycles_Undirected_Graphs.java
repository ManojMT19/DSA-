import java.util.*;

public class G_13_Detect_Cycles_Undirected_Graphs
{
    public static boolean bfs(int src, int visited[], int adj[][])
    {
        // we can implement this by storing the parent inside visited array

        Queue<int[]> q = new LinkedList<>();
        visited[src] = 1;
        q.add(new int[] { src, -1 });

        while (!q.isEmpty())
        {
            int n[] = q.poll();
            int node = n[0];
            int parent = n[1];

            for (int i : adj[node])
            {
                if (visited[i] != 1)
                {
                    visited[i] = 1;
                    q.add(new int[] { i, node });
                } else if (parent != i)
                {
                    return true;
                }

            }
        }
        return false;
    }

    public static boolean detectCycle_BFS(int V, int adj[][])
    {
        int visited[] = new int[V];
        for (int i = 0; i < V; i++)
        {
            if (visited[i] != 1)
            {
                if (bfs(i, visited, adj))
                    return true;
            }
        }

        return false;
    }

    public static boolean dfs(int node, int parent, int visited[], int adj[][])
    {
        visited[node] = 1;

        for (int adjNode : adj[node])
        {
            if (visited[adjNode] != 1)
            {
                if (dfs(adjNode, node, visited, adj))
                {
                    return true;
                }
            } else if (adjNode != parent)
            {
                return true;
            }
        }
        return false;
    }

    public static boolean detectCycle_DFS(int V, int adj[][])
    {
        int visited[] = new int[V];
        for (int i = 0; i < V; i++)
        {
            visited[i] = 0;
        }
        for (int i = 0; i < V; i++)
        {
            if (visited[i] != 1)
            {
                visited[i] = -1;
                if (dfs(i,0, visited, adj))
                    return true;
            }
        }

        return false;
    }

    public static void main(String[] args)
    {
        int V = 4;

        int adj1[][] = { { 1, 2 }, { 0, 2 }, { 0, 1, 3 }, { 2 } };

        int adj2[][] = { { 1 }, { 0, 2 }, { 1, 3 }, { 2 } };

        System.out.println(detectCycle_BFS(V, adj1));
        System.out.println(detectCycle_BFS(V, adj2));

        System.out.println(detectCycle_DFS(V, adj1));
        System.out.println(detectCycle_DFS(V, adj2));

    }
}
