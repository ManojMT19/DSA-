import java.util.ArrayList;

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

public class G_39_No_of_Provinces // LC 547
{

    public static int findCircleNum(int[][] isConnected)
    {
        int n = isConnected.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++)
        {
            adj.add(new ArrayList<>());
        }

        for (int i = 1; i <= n; i++)
        {
            for (int j = 1; j <= n; j++)
            {
                if (i == j)
                    continue;
                if (isConnected[i - 1][j - 1] == 1)
                {
                    adj.get(i).add(j);
                }
            }
        }

        DisjointSet ds = new DisjointSet(n);

        for (int i = 1; i <= n; i++)
        {
            for (int j : adj.get(i))
            {
                ds.unionByRank(i, j);
            }
        }

        int count = 0;
        for (int i = 1; i <= n; i++)
        {
            if (ds.findUltimateParent(i) == i)
                count++;
        }

        return count;
    }

    public static void main(String[] args)
    {
        int[][] isConnected = new int[][] { { 1, 1, 0 }, { 1, 1, 0 }, { 0, 0, 1 } };

        System.out.println(findCircleNum(isConnected));
    }
}
