public class G_15_Detect_Cycles_Directed_Graph
{
    public static boolean dfs_check(int node, int adj[][], int visited[], int path_visited[])
    {
        visited[node] = 1;
        path_visited[node] = 1;

        for (int it : adj[node])
        {
            if (visited[it] == 0)// if node is not visited
            {
                if (dfs_check(it, adj, visited, path_visited) == true)
                {
                    return true;
                }
            } else if (path_visited[it] == 1)// if node is already visited in the same path
            {
                return true;
            }
        }

        path_visited[node] = 0;
        return false;
    }

    public static boolean isCyclic(int V, int adj[][])
    {
        int visited[] = new int[V];
        int pasthVis[] = new int[V];

        for (int i = 0; i < V; i++)
        {
            if (visited[i] == 0)
            {
                if (dfs_check(i, adj, visited, pasthVis) == true)
                {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args)
    {
        int V1 = 4;
        int[][] cycle = { { 1 }, { 2 }, { 0, 3 }, {} };

        System.out.println(isCyclic(V1, cycle));

        int V2 = 4;
        int[][] NoCycle = { { 1, 2 }, { 3 }, { 3 }, {} };

        System.out.println(isCyclic(V2, NoCycle));
    }
}
