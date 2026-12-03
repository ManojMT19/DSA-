import java.util.*;

public class G_14_Bipertite_Graph
{
    public static boolean dfs_color(int node, int color, int visited[], int graph[][])
    {
        visited[node] = color;

        for (int adjNode : graph[node])
        {
            if (visited[adjNode] == -1)
            {
                if (dfs_color(adjNode, 1 - color, visited, graph) == false)
                    return false;
            } 
            else if (visited[adjNode] == color)
                return false;
        }
        return true;
    }

    public static boolean isBipartite_DFS(int[][] graph) // LC 785
    {
        int n = graph.length;
        int visited[] = new int[n];

        for (int i = 0; i < n; i++)
        {
            visited[i] = -1;
        }

        for (int i = 0; i < n; i++)
        {
            if (visited[i] == -1)
            {
                if (dfs_color(i, 0, visited, graph) == false)
                {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean bfs_color(int node, int color, int visited[], int graph[][])
    {
        visited[node] = color;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{node , color});

        while (!q.isEmpty()) 
        {
            int n[] = q.poll();
            int src = n[0];
            int col = n[1];

            for(int adjNode : graph[src])
            {
                if(visited[adjNode] == -1)
                {
                    visited[adjNode] = 1-col;
                    q.add(new int[]{adjNode,1-col});
                }
                else if(visited[adjNode] == col)
                {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isBipartite_BFS(int[][] graph) // LC 785
    {
        int n = graph.length;
        int visited[] = new int[n];

        for (int i = 0; i < n; i++)
        {
            visited[i] = -1;
        }

        for (int i = 0; i < n; i++)
        {
            if (visited[i] == -1)
            {
                if (bfs_color(i, 0, visited, graph) == false)
                {
                    return false;
                }
            }
        }
        return true;
    }

    // TC: O(V + E)
    // SC: O(V)
    
    public static void main(String[] args)
    {
        int[][] graph = new int[][] { { 1, 2, 3 }, { 0, 2 }, { 0, 1, 3 }, { 0, 2 } };
        int[][] graph2 = new int[][]{{1, 3}, {0, 2}, {1, 3}, {0, 2}};

        System.out.println(isBipartite_DFS(graph));
        System.out.println(isBipartite_BFS(graph));

        System.out.println(isBipartite_DFS(graph2));
        System.out.println(isBipartite_BFS(graph2));

    }
}
