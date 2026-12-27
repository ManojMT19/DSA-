class Disjoint_Set
{
    int[] parent;
    int[] rank;
    int[] size;

    Disjoint_Set(int n)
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

    // Union by Size
    void unionBySize(int u, int v)
    {
        int pu = findUltimateParent(u);
        int pv = findUltimateParent(v);

        if (pu == pv)
        {
            return;
        }

        if (size[pu] < size[pv])
        {
            parent[pu] = pv;
            size[pv] += size[pu];
        } else
        {
            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }

    // Check whether two nodes belong to the same component
    boolean isConnected(int u, int v)
    {
        return findUltimateParent(u) == findUltimateParent(v);
    }
}

/*
    - TC: O(alpha(N)) amortized per operation.
    - SC: O(N).
*/

public class Main_DisjointSet
{
    public static void main(String[] args)
    {
        Disjoint_Set ds = new Disjoint_Set(7);

        ds.unionBySize(1, 2);
        ds.unionBySize(2, 3);
        ds.unionBySize(4, 5);
        ds.unionBySize(6, 7);
        ds.unionBySize(5, 6);
        ds.unionBySize(3, 7);

        System.out.println(ds.isConnected(1, 7)); // true
        System.out.println(ds.isConnected(1, 5)); // true
        System.out.println(ds.isConnected(1, 8)); // Invalid node index
    }
}
