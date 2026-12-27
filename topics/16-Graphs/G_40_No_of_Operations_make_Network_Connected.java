import java.util.*;

class DisjointSet
{
    int[] parent;
    int[] rank;
    int[] size;

    DisjointSet(int n)
    {
        parent = new int[n + 1];
        rank = new int[n + 1];
        size = new int[n + 1];

        for (int i = 0; i <= n; i++)
        {
            parent[i] = i;
            rank[i] = 0;
            size[i] = 1;
        }
    }

    // Find Ultimate Parent with Path Compression
    int findUltimateParent(int node)
    {
        if (node < 0 || node >= parent.length)
        {
            throw new IllegalArgumentException("Invalid node: " + node);
        }

        if (node == parent[node])
        {
            return node;
        }

        parent[node] = findUltimateParent(parent[node]);

        return parent[node];
    }

    // Union by Rank
    void unionByRank(int u, int v)
    {
        int pu = findUltimateParent(u);
        int pv = findUltimateParent(v);

        if (pu == pv)
        {
            return;
        }

        if (rank[pu] < rank[pv])
        {
            parent[pu] = pv;
        } else if (rank[pv] < rank[pu])
        {
            parent[pv] = pu;
        } else
        {
            parent[pv] = pu;
            rank[pu]++;
        }
    }

    // Check whether two nodes belong to the same component
    boolean isConnected(int u, int v)
    {
        return findUltimateParent(u) == findUltimateParent(v);
    }
}

public class G_40_No_of_Operations_make_Network_Connected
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

    public static int findCircleNum(int n, int[][] connections) // LC 547
    {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++)
        {
            adj.add(new ArrayList<>());
        }

        // Build undirected graph
        for (int i = 0; i < connections.length; i++)
        {
            int u = connections[i][0];
            int v = connections[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++)
        {
            if (!visited[i])
            {
                count++;
                dfs(i, adj, visited);
            }
        }

        return count;
    }

    public static int makeConnected(int n, int[][] connections) // LC 1319
    {
        int line = connections.length;
        if (line < n - 1)
            return -1;

        return findCircleNum(n, connections) - 1;

        // No of connected components - 1
    }

    // -------------------------------------------------------------------------------------------------------

    public static int makeConnected_disjoint(int n, int[][] edges) // LC 1319
    {
        // in this first we calculate no of extra edges then calculate whether those extras are enough to join all components or not
        
        DisjointSet ds = new DisjointSet(n);
        int countExtras = 0;

        for (int i = 0; i < edges.length; i++)
        {
            int u = edges[i][0];
            int v = edges[i][1];

            if (ds.findUltimateParent(u) == ds.findUltimateParent(v))
            {
                countExtras++;
            } 
            else
            {
                ds.unionByRank(u, v);
            }
        }

        int countC = 0;
        for (int i = 0; i < n; i++)
        {
            if (ds.findUltimateParent(i) == i)
            {
                countC++;
            }
        }

        int ans = countC - 1;

        if (countExtras >= ans)
            return ans;

        return -1;
    }

    public static void main(String[] args)
    {
        int n = 6;
        int[][] connections = new int[][] { { 0, 1 }, { 0, 2 }, { 0, 3 }, { 1, 2 }, { 1, 3 } };

        System.out.println(makeConnected(n, connections));
        System.out.println(makeConnected_disjoint(n, connections));
    }
}