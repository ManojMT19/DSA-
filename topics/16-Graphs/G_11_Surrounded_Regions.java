import java.util.LinkedList;
import java.util.Queue;

public class G_11_Surrounded_Regions
{
    public static char[][] solve(char[][] board) // LC 130
    {
        int m = board.length;
        int n = board[0].length;

        int visited[][] = new int[m][n];
        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < m; i++)
        {
            if (board[i][0] == 'O' && visited[i][0] != 1)
            {
                q.add(new int[] { i, 0 });
                visited[i][0] = 1;
            }
        }
        for (int j = 0; j < n; j++)
        {
            if (board[0][j] == 'O' && visited[0][j] != 1)
            {
                q.add(new int[] { 0, j });
                visited[0][j] = 1;
            }
        }
        for (int i = 0; i < m; i++)
        {
            if (board[i][n - 1] == 'O' && visited[i][n - 1] != 1)
            {
                q.add(new int[] { i, n - 1 });
                visited[i][n - 1] = 1;
            }
        }
        for (int j = 0; j < n; j++)
        {
            if (board[m - 1][j] == 'O' && visited[m - 1][j] != 1)
            {
                q.add(new int[] { m - 1, j });
                visited[m - 1][j] = 1;
            }
        }

        int drow[] = { -1, 0, 1, 0 };
        int dcol[] = { 0, 1, 0, -1 };

        while (!q.isEmpty())
        {
            int node[] = q.poll();
            int r = node[0];
            int c = node[1];

            for (int i = 0; i < 4; i++)
            {
                int row = r + drow[i];
                int col = c + dcol[i];

                if (row >= 0 && row < m && col >= 0 && col < n && board[row][col] == 'O' && visited[row][col] != 1)
                {
                    q.add(new int[] { row, col });
                    visited[row][col] = 1;
                }
            }
        }

        char ans[][] = new char[m][n];
        for (int i = 0; i < m; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (visited[i][j] != 1)
                {
                    ans[i][j] = 'X';
                    board[i][j] = 'X';
                }
                else
                {
                    ans[i][j] = 'O';
                    board[i][j] = 'O';
                }
            }
        }

        return ans;

        // TC = O(m*n)
        // SC = O(m*n)

    }

    public static void main(String[] args)
    {
        char[][] board = new char[][] { { 'X', 'X', 'X', 'X' }, { 'X', 'O', 'O', 'X' }, { 'X', 'X', 'O', 'X' },
                { 'X', 'O', 'X', 'X' } };

        char r[][] = solve(board);

        for (int i = 0; i < r.length; i++)
        {
            for (int j = 0; j < r[0].length; j++)
            {
                System.out.print(r[i][j]);
            }
            System.out.println();
        }
    }
}