import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class G_42_No_of_Islands_2
{
    public static void bfs(int i, int j, int[][] grid, char visited[][], Queue<int[]> q, int m, int n)
    {
        visited[i][j] = '1';
        q.add(new int[] { i, j });

        while (!q.isEmpty())
        {
            int node[] = q.poll();
            int u = node[0];
            int v = node[1];

            if (u - 1 >= 0 && grid[u - 1][v] == 1 && visited[u - 1][v] != '1')
            {
                q.add(new int[] { u - 1, v });
                visited[u - 1][v] = '1';
            }
            if (u + 1 < m && grid[u + 1][v] == 1 && visited[u + 1][v] != '1')
            {
                q.add(new int[] { u + 1, v });
                visited[u + 1][v] = '1';
            }
            if (v - 1 >= 0 && grid[u][v - 1] == 1 && visited[u][v - 1] != '1')
            {
                q.add(new int[] { u, v - 1 });
                visited[u][v - 1] = '1';
            }
            if (v + 1 < n && grid[u][v + 1] == 1 && visited[u][v + 1] != '1')
            {
                q.add(new int[] { u, v + 1 });
                visited[u][v + 1] = '1';
            }
        }
    }

    public static int numIslands(int[][] grid) // LC 200
    {
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        char visited[][] = new char[m][n];

        int count = 0;

        for (int i = 0; i < m; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (grid[i][j] == 1 && visited[i][j] != '1')
                {
                    count += 1;
                    bfs(i, j, grid, visited, q, m, n);
                }
            }
        }
        return count;
        // TC = O(m*n)
        // SC = O(m*n)
    }

    public static List<Integer> numIslands2_Brute(int m, int n, int[][] positions) // LC 305
    {
        List<Integer> ans = new ArrayList<>();
        int grid[][] = new int[m][n];

        for (int i = 0; i < m; i++)
        {
            for (int j = 0; j < n; j++)
            {
                grid[i][j] = 0;
            }
        }
        for (int it[] : positions)
        {
            int row = it[0];
            int col = it[1];

            grid[row][col] = 1;

            int temp = numIslands(grid);

            ans.add(temp);
        }
        return ans;
    }

    public static boolean isValid(int adjCol , int adjRow , int m , int n)
    {
        return adjRow >= 0 && adjRow < m && adjCol >= 0 && adjCol < n;
    }

    public static List<Integer> numIslands2_Optimal_Disjoint(int m, int n, int[][] positions) // LC 305
    {
        DisjointSet ds = new DisjointSet(n*m);

        int visited[][] = new int[m][n];
        int count = 0;
        List<Integer> ans = new ArrayList<>();

        int len = positions.length;

        for (int i = 0; i < len; i++) {
            int row = positions[i][0];
            int col = positions[i][1];
            
            if(visited[row][col] == 1)
            {
                ans.add(count);
                continue;
            }

            visited[row][col] = 1;
            count++;

            int dr[] = {-1,0,1,0};
            int dc[] = {0,1,0,-1};

            for (int index = 0; index < 4; index++) {
                int adjRow = row + dr[index];
                int adjCol = col + dc[index];
                
                if (isValid(adjCol, adjRow, m, n)) 
                {
                    if (visited[adjRow][adjCol] == 1) 
                    {
                        int nodeNo = row * m + col;
                        int adjNodeNo = adjRow * m + adjCol;
                        
                        if (ds.findUltimateParent(nodeNo) != ds.findUltimateParent(adjNodeNo)) 
                        {
                            count--;
                            ds.unionByRank(nodeNo, adjNodeNo);    
                        }
                    }    
                }
            }
            ans.add(count);
        }
        return ans;
    }

    public static void main(String[] args)
    {
        int m = 5, n = 5;

        int[][] positions = { { 0, 0 }, { 0, 1 }, { 1, 1 }, { 2, 1 }, { 2, 3 }, { 3, 3 }, { 4, 3 }, { 4, 4 }, { 3, 0 }, { 4, 0 } };

        System.out.println(numIslands2_Brute(m, n, positions));
        System.out.println(numIslands2_Optimal_Disjoint(m, n, positions));

    }
}
