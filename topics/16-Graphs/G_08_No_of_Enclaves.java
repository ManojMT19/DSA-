public class G_08_No_of_Enclaves
{
    public static void dfs(int i, int j, int[][] grid, int[][] visited, int add[],int m ,int n)
    {
        visited[i][j] = 1;
        add[0] += 1;
        if (i - 1 >= 0 && grid[i - 1][j] == 1 && visited[i - 1][j] != 1)
        {
            dfs(i-1, j, grid, visited, add, m, n);
        }
        if (i + 1 < m && grid[i + 1][j] == 1 && visited[i + 1][j] != 1)
        {
            dfs(i+1, j, grid, visited, add, m, n);
        }
        if (j - 1 >= 0 && grid[i][j - 1] == 1 && visited[i][j - 1] != 1)
        {
            dfs(i, j-1, grid, visited, add, m, n);
        }
        if (j + 1 < n && grid[i][j + 1] == 1 && visited[i][j + 1] != 1)
        {
            dfs(i, j+1, grid, visited, add, m, n); 
        }
    }

    public static  int numEnclaves(int[][] grid)  // LC 1020
    {
        int m = grid.length;
        int n = grid[0].length;

        int count_1 = 0;
        for (int i = 0; i < grid.length; i++)
        {
            for (int j = 0; j < grid[0].length; j++)
            {
                if(grid[i][j] == 1)count_1 += 1;
            }
        }

        int add[] = new int[1];
        int[][] visited = new int[m][n];

        for(int j = 0 ; j < n ; j++)
        {
            if(grid[0][j] == 1 && visited[0][j] != 1)
            {
                dfs(0 , j , grid , visited , add,m,n);
            }
        }
        for(int j = 0 ; j < n ; j++)
        {
            if(grid[m-1][j] == 1 && visited[m-1][j] != 1)
            {
                dfs(m-1 , j , grid , visited , add,m,n);
            }
        }
        for(int i = 0 ; i < m ; i++)
        {
            if(grid[i][0] == 1 && visited[i][0] != 1)
            {
                dfs(i , 0 , grid , visited , add,m,n);
            }
        }
        for(int i = 0 ; i < m ; i++)
        {
            if(grid[i][n-1] == 1 && visited[i][n-1] != 1)
            {
                dfs(i , n-1 , grid , visited , add,m,n);
            }
        }
        
        return count_1 - add[0];

        // TC = O(m*n)
        // SC = O(m*n)
    }

    public static void main(String[] args) 
    {
        int[][] grid1 = new int[][]{{0, 0, 0, 0}, {1, 0, 1, 0}, {0, 1, 1, 0}, {0, 0, 0, 0}};
        int[][] grid2 = new int[][]{{0, 1, 1, 0}, {0, 0, 1, 0}, {0, 0, 1, 0}, {0, 0, 0, 0}};

        System.out.println(numEnclaves(grid1));
        System.out.println(numEnclaves(grid2));
    }
}
