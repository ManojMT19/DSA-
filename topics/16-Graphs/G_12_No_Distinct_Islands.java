import java.util.ArrayList;
import java.util.HashSet;

public class G_12_No_Distinct_Islands
{
    public static void dfs(int row, int col, int grid[][], int visited[][], ArrayList<String> list, int base_row,
            int base_col)
    {
        visited[row][col] = 1;
        list.add((row - base_row)+" , "+(col - base_col ));

        int delrow[] = { -1, 0, 1, 0 };
        int delcol[] = { 0, 1, 0, -1 };

        for (int i = 0; i < 4; i++)
        {
            int r = row + delrow[i];
            int c = col + delcol[i];

            if (r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && visited[r][c] != 1 && grid[r][c] == 1)
            {
                dfs(r, c, grid, visited, list, base_row, base_col);
            }
        }
    }

    public static int countDistinctIslands(int[][] grid) // LC 694
    {
        int m = grid.length;
        int n = grid[0].length;

        int visited[][] = new int[m][n];

        HashSet<ArrayList<String>> set = new HashSet<>();

        for (int i = 0; i < m; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (grid[i][j] == 1 && visited[i][j] != 1)
                {
                    ArrayList<String> list = new ArrayList<>();
                    int base_row = i;
                    int base_col = j;
                    dfs(i, j, grid, visited, list, base_row, base_col);
                    set.add(list);
                }
            }
        }
        return set.size();

        // TC = O(m*n)
        // SC = O(m*n)
    }

    public static void main(String[] args)
    {
        int grid1[][] = {{ 1, 1, 0, 0, 0 }, 
                        { 1, 1, 0, 0, 0 }, 
                        { 0, 0, 0, 1, 1 }, 
                        { 0, 0, 0, 1, 1 }};

        int grid2[][] = {{ 1, 1, 0, 1, 1 }, 
                        { 1, 0, 0, 0, 0 }, 
                        { 0, 0, 0, 0, 1 }, 
                        { 1, 1, 0, 1, 1 }};

        System.out.println(countDistinctIslands(grid1));
        System.out.println(countDistinctIslands(grid2));

    }
}
