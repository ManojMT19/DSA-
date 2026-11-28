import java.util.LinkedList;
import java.util.Queue;

public class G_06_No_of_Islands
{
    public static void bfs(int i , int j, char[][] grid , char visited[][] , Queue<int []> q, int m , int n)
    {
        visited[i][j] = '1';
        q.add(new int[]{i,j});

        while (!q.isEmpty()) 
        {
            int node[] = q.poll();
            int u = node[0];
            int v = node[1];
            
            if(u-1 >= 0 && grid[u-1][v] == '1' && visited[u-1][v] != '1')
            {
                q.add(new int[]{u-1 , v});
                visited[u-1][v] = '1';
            }
            if(u+1 < m && grid[u+1][v] == '1' && visited[u+1][v] != '1')
            {
                q.add(new int[]{u+1 , v});
                visited[u+1][v] = '1';
            }
            if(v-1 >= 0 && grid[u][v-1] == '1' && visited[u][v-1] != '1')
            {
                q.add(new int[]{u , v-1});
                visited[u][v-1] = '1';
            }
            if(v+1 < n && grid[u][v+1] == '1' && visited[u][v+1] != '1')
            {
                q.add(new int[]{u , v+1});
                visited[u][v+1] = '1';
            }  
        }
    }
    public static  int numIslands(char[][] grid)  // LC 200
    {
        int m = grid.length;
        int n = grid[0].length;
        
        Queue<int []> q = new LinkedList<>();
        char visited[][] = new char[m][n];
        
        int count = 0;

        for(int i = 0 ; i < m ; i++)
        {
            for(int j = 0 ; j < n ; j++)
            {
                if(grid[i][j] == '1' && visited[i][j] != '1')
                {
                    count+= 1;
                    bfs(i , j , grid, visited , q, m , n);
                }
            }
        }
        return count;
        // TC = O(m*n)
        // SC = O(m*n)
    }

    public static void main(String[] args) {
        char[][] grid = new char[][]{{'1', '1', '1', '1', '0'}, 
                                    {'1', '1', '0', '1', '0'}, 
                                    {'1', '1', '0', '0', '0'}, 
                                    {'0', '0', '0', '0', '0'}};

        System.out.println(numIslands(grid));
    }
}
