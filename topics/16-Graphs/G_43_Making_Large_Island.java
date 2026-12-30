import java.util.*;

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

public class G_43_Making_Large_Island  // LC 827
{
    public static boolean isValid(int row, int col, int n)
    {
        return row < n && row >= 0 && col < n && col >= 0;
    }

    public static int largestIsland(int[][] grid) // LC 827
    {
        int n = grid.length;
        Disjoint_Set ds = new Disjoint_Set(n * n);

        int dr[] = { -1, 0, 1, 0 };
        int dc[] = { 0, 1, 0, -1 };

        for (int row = 0; row < n; row++)
        {
            for (int col = 0; col < n; col++)
            {
                if (grid[row][col] == 0)
                    continue;

                for (int i = 0; i < 4; i++)
                {
                    int newRow = row + dr[i];
                    int newCol = col + dc[i];

                    if (isValid(newRow, newCol, n) && grid[newRow][newCol] == 1)
                    {
                        int nodeNo = row * n + col;
                        int adjNodeNo = newRow * n + newCol;

                        ds.unionBySize(nodeNo, adjNodeNo);
                    }
                }
            }
        }

        int ans = 0;
        for (int row = 0; row < n; row++)
        {
            for (int col = 0; col < n; col++)
            {
                if (grid[row][col] == 1)
                {
                    continue;
                }

                HashSet<Integer> set = new HashSet<>();

                for (int i = 0; i < 4; i++) 
                {
                    int newRow = row + dr[i];
                    int newCol = col + dc[i];

                    if (isValid(newRow, newCol, n) && grid[newRow][newCol] == 1)
                    {
                        set.add(ds.findUltimateParent(newRow * n + newCol));
                    }
                }

                int  totalsize = 0;
                for (Integer integer : set) 
                {
                    totalsize += ds.size[integer];
                }

                ans = Math.max(ans, totalsize + 1);
            }
        }

        for (int cell = 0; cell < n*n; cell++) 
        {
            ans = Math.max(ans, ds.size[ds.findUltimateParent(cell)]);
        }

        return ans;

        // Time Complexity: O(n^2 * α(n^2))
        // Space Complexity: O(n^2)
    }

    public static void main(String[] args) 
    {
        int[][] grid = new int[][]{{1, 0}, {0, 1}};

        System.out.println(largestIsland(grid));
    }
}
