import java.util.LinkedList;
import java.util.Queue;

public class G_07_Flood_Fill
{
    public static void bfs(int i, int j, int[][] image, int visited[][], Queue<int[]> q, int color, int n, int m, int early)
    {
        visited[i][j] = 1;
        q.add(new int[] { i, j });

        while (!q.isEmpty())
        {
            int node[] = q.poll();
            int u = node[0];
            int v = node[1];
            image[u][v] = color;

            if (u - 1 >= 0 && image[u - 1][v] == early && visited[u - 1][v] != 1)
            {
                q.add(new int[] { u - 1, v });
                visited[u - 1][v] = 1;
            }
            if (u + 1 < m && image[u + 1][v] == early && visited[u + 1][v] != 1)
            {
                q.add(new int[] { u + 1, v });
                visited[u + 1][v] = 1;
            }
            if (v - 1 >= 0 && image[u][v - 1] == early && visited[u][v - 1] != 1)
            {
                q.add(new int[] { u, v - 1 });
                visited[u][v - 1] = 1;
            }
            if (v + 1 < n && image[u][v + 1] == early && visited[u][v + 1] != 1)
            {
                q.add(new int[] { u, v + 1 });
                visited[u][v + 1] = 1;
            }
        }
    }

    public static int[][] floodFill(int[][] image, int sr, int sc, int color) // LC 733
    {
        int m = image.length;
        int n = image[0].length;
        int visited[][] = new int[m][n];
        Queue<int[]> q = new LinkedList<>();

        int early = image[sr][sc];

        bfs(sr, sc, image, visited, q, color, n, m, early);

        return image;
    }

    public static void main(String[] args)
    {
        int[][] image = new int[][] { { 1, 1, 1 }, { 1, 1, 0 }, { 1, 0, 1 } };
        int sr = 1;
        int sc = 1;
        int color = 2;

        int r[][] = floodFill(image, sr, sc, color);

        for(int i = 0 ; i < r.length ; i++)
        {
            for(int j = 0 ; j < r[0].length ;j++)
            {
                System.out.print(r[i][j]+" ");
            }
            System.out.println();
        }
    }
}

