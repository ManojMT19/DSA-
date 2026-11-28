import java.util.ArrayList;

public class G_03_Connected_Components
{
    public static void dfs(int n, ArrayList<ArrayList<Integer>> adj, boolean visited[])
    {
        visited[n] = true;

        for (Integer it : adj.get(n))
        {
            if (visited[it] == false)
            {
                visited[it] = true;
                dfs(it, adj, visited);
            }
        }
    }

    public static int No_of_Components(int V, int[][] edges) // Geeks for Geeks
    {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= V; i++)
        {
            adj.add(new ArrayList<>());
        }

        for (int edge[] : edges)
        {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean visited[] = new boolean[V + 1];
        int count = 0;

        for (int i = 0; i < V; i++)
        {
            if (visited[i] == false)
            {
                count++;
                dfs(i, adj, visited);
            }
        }
        return count;
    }

    public static int findCircleNum(int[][] isConnected)  // LC 547
    {
        int n = isConnected.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= isConnected.length; i++)
        {
            adj.add(new ArrayList<>());
        }

        for(int i = 0 ; i < isConnected.length ; i++)
        {
            for(int j = 0 ; j < isConnected[i].length ;j++)
            {
                if(isConnected[i][j] == 1 && i != j)
                {
                    adj.get(i).add(j);
                }
            }
        }

        boolean visited[] = new boolean[n + 1];
        int count = 0;

        for (int i = 0; i < n; i++)
        {
            if (visited[i] == false)
            {
                count++;
                dfs(i, adj, visited);
            }
        }
        return count;
    }

    public static void main(String[] args)
    {
        int edges[][] = { { 0, 1 }, { 2, 1 }, { 3, 4 } };
        int V = 5;

        System.out.println(No_of_Components(V, edges));

        int[][] isConnected = new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}};
        
        System.out.println(findCircleNum(isConnected));

    }
}
