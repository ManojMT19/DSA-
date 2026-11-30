import java.util.LinkedList;
import java.util.Queue;

public class G_09_Rotten_Oranges
{
    public static int orangesRotting(int[][] grid) // LC 994
    {
        int m = grid.length;
        int n = grid[0].length;

        int visited[][] = new int[m][n];
        Queue<int[]> q = new LinkedList<>();
        int minTime = 0;

        for (int i = 0; i < m; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (grid[i][j] == 2)
                {
                    visited[i][j] = 2;
                    q.add(new int[] { i, j, 0 });
                }
            }
        }

        while (!q.isEmpty())
        {
            int node[] = q.poll();

            int i = node[0];
            int j = node[1];
            int time = node[2];
            minTime = Math.max(minTime, time);

            if (i - 1 >= 0 && grid[i - 1][j] == 1 && visited[i - 1][j] != 2)
            {
                q.add(new int[] { i - 1, j, time + 1 });
                visited[i-1][j] = 2;
            }
            if (i + 1 < m && grid[i + 1][j] == 1 && visited[i + 1][j] != 2)
            {
                q.add(new int[] { i + 1, j, time + 1 });
                visited[i+1][j] = 2;
            }
            if (j - 1 >= 0 && grid[i][j - 1] == 1 && visited[i][j - 1] != 2)
            {
                q.add(new int[] { i, j - 1, time + 1 });
                visited[i][j-1] = 2;
            }
            if (j + 1 < n && grid[i][j + 1] == 1 && visited[i][j + 1] != 2)
            {
                q.add(new int[] { i, j + 1, time + 1 });
                visited[i][j+1] = 2;
            }
        }

        for (int i = 0; i < m; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (visited[i][j] != 2 && grid[i][j] == 1)
                {
                    return -1;
                }
            }
        }

        return minTime;

        // TC = O(m*n)
        // SC = O(m*n)
    }

    public static void main(String[] args)
    {
        int[][] grid1 = new int[][] { { 2, 1, 1 }, { 1, 1, 0 }, { 0, 1, 1 } };
        int[][] grid2 = new int[][] { { 2, 1, 1 }, { 0, 1, 1 }, { 1, 0, 1 } };

        System.out.println(orangesRotting(grid1));
        System.out.println(orangesRotting(grid2));
    }
}
