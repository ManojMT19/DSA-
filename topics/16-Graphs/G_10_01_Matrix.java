import java.util.LinkedList;
import java.util.Queue;

public class G_10_01_Matrix
{
    /*
        put the number to which they ask nearest, 
        example : in this they asked nearest 0 so we first updated queue with all 0
        example : if they asked asked nearest 1 for all zeros present we should put all 1 into queue first
    
        LC 542 – 01 Matrix: Find nearest 0 → Insert all 0s first.
        If asked to find the nearest 1 for every cell → Insert all 1s first.
        LC 994 – Rotting Oranges: All initially rotten oranges (2) are starting points → Insert all 2s first.
    */


    public static int[][] updateMatrix(int[][] mat) // LC 542
    {
        int m = mat.length;
        int n = mat[0].length;

        int dist[][] = new int[m][n];
        int visit[][] = new int[m][n];
        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < m; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (mat[i][j] == 0)
                {
                    q.add(new int[] { i, j, 0 });
                    dist[i][j] = 0;
                    visit[i][j] = 1;
                } else
                {
                    dist[i][j] = Integer.MAX_VALUE;
                }
            }
        }

        int drow[] = { -1, 0, 1, 0 };
        int dcol[] = { 0, 1, 0, -1 };

        while (!q.isEmpty())
        {
            int node[] = q.poll();
            int r = node[0];
            int c = node[1];
            int d = node[2];

            dist[r][c] = d;

            for (int i = 0; i < 4; i++)
            {
                int row = r + drow[i];
                int col = c + dcol[i];

                if (row >= 0 && row < m && col >= 0 && col < n && mat[row][col] == 1 && visit[row][col] != 1)
                {
                    q.add(new int[] { row, col, d + 1 });
                    visit[row][col] = 1;
                }
            }
        }

        return dist;
        
        // TC = O(m*n)
        // SC = O(m*n)
    }

    public static void main(String[] args)
    {
        int[][] mat = new int[][] { { 0, 0, 0 }, { 0, 1, 0 }, { 1, 1, 1 } };

        int ans[][] = updateMatrix(mat);

        for (int i = 0; i < ans.length; i++)
        {
            for (int j = 0; j < ans[0].length; j++)
            {
                System.out.print(ans[i][j]);
            }
            System.out.println();
        }
    }
}
