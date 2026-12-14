import java.util.*;

public class G_29_Shortest_Dist_Binary_Matrix // LC 1091
{
    public static int shortestPathBinaryMatrix(int[][] grid)
    {
        int n = grid.length;

        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1)
        {
            return -1;
        }

        int destination[] = { n - 1, n - 1 };

        int dist[][] = new int[n][n];
        for (int i = 0; i < dist.length; i++)
        {
            for (int j = 0; j < dist[i].length; j++)
            {
                dist[i][j] = (int) 1e9;
            }
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.add(new int[] { 1, 0, 0 });

        dist[0][0] = 1;

        int r[] = { -1, -1, -1, 0, 0, 1, 1, 1 };
        int c[] = { -1, 0, 1, -1, 1, -1, 0, 1 };

        while (!pq.isEmpty())
        {
            int temp[] = pq.poll();
            int d = temp[0];
            int r1 = temp[1];
            int c1 = temp[2];

            if (destination[0] == r1 && destination[1] == c1)
                return d;

            if (d > dist[r1][c1])
            {
                continue;
            }

            for (int i = 0; i < 8; i++)
            {
                int row = r1 + r[i];
                int col = c1 + c[i];

                if (row >= 0 && row < n && col >= 0 && col < n && grid[row][col] == 0)
                {
                    if (d + 1 < dist[row][col])
                    {
                        dist[row][col] = d + 1;
                        pq.add(new int[] { d + 1, row, col });
                    }
                }
            }
        }
        return -1;
    }

    public static void main(String[] args)
    {
        int[][] grid = new int[][] { { 0, 0, 0 }, { 1, 1, 0 }, { 1, 1, 0 } };
        System.out.println(shortestPathBinaryMatrix(grid));

    }
}
