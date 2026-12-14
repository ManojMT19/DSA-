import java.util.*;

public class G_30_Path_With_Min_Effort
{
    public static int minimumEffortPath(int[][] heights) // LC 1631
    {
        int m = heights.length;
        int n = heights[0].length;

        int dist[][] = new int[m][n];

        for (int i = 0; i < dist.length; i++)
        {
            for (int j = 0; j < dist[i].length; j++)
            {
                dist[i][j] = (int) 1e9;
            }
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        pq.add(new int[] { 0, 0, 0 });
        dist[0][0] = 0;

        int r[] = { -1, 0, 1, 0 };
        int c[] = { 0, 1, 0, -1 };

        while (!pq.isEmpty())
        {
            int temp[] = pq.poll();

            int effort = temp[0];
            int row = temp[1];
            int col = temp[2];

            if (effort > dist[row][col])
            {
                continue;
            }

            if (row == m - 1 && col == n - 1)
            {
                return effort;
            }

            for (int i = 0; i < 4; i++)
            {
                int newRow = row + r[i];
                int newCol = col + c[i];

                if (newRow >= 0 && newRow < m && newCol >= 0 && newCol < n)
                {
                    int diff = Math.abs(heights[row][col] - heights[newRow][newCol]);

                    int newEffort = Math.max(effort, diff);

                    if (newEffort < dist[newRow][newCol])
                    {
                        dist[newRow][newCol] = newEffort;

                        pq.add(new int[] { newEffort, newRow, newCol });
                    }
                }
            }
        }

        return 0;

        // TC = E log V = (n*m*4) log (n*m)
    }

    public static void main(String[] args)
    {
        int[][] heights = new int[][]{{1, 2, 2}, {3, 8, 2}, {5, 3, 5}};
        System.out.println((minimumEffortPath(heights)));

    }
}
