import java.util.ArrayList;
import java.util.Arrays;

public class G_34_Bellman_Ford_Algo
{
    public static int[] bellman_ford(ArrayList<ArrayList<Integer>> edges, int v, int src)
    {
        int dist[] = new int[v];
        for (int i = 0; i < v; i++)
        {
            dist[i] = (int) 1e8;
        }

        dist[src] = 0;

        for (int i = 0; i < v; i++)
        {
            for (ArrayList<Integer> it : edges)
            {
                int x = it.get(0);
                int y = it.get(1);
                int wt = it.get(2);

                if (dist[x] != 1e8 && dist[x] + wt < dist[y])
                {
                    dist[y] = dist[x] + wt;
                }
            }
        }

        for (ArrayList<Integer> it : edges)
        {
            int x = it.get(0);
            int y = it.get(1);
            int wt = it.get(2);

            if (dist[x] != 1e8 && dist[x] + wt < dist[y])
            {
                return new int[] {-1};
            }
        }
        return dist;
    }
    public static void main(String[] args) 
    {
        int v = 5;
        int src = 0;

        ArrayList<ArrayList<Integer>> edges = new ArrayList<>();

        edges.add(new ArrayList<>(Arrays.asList(0, 1, 2)));
        edges.add(new ArrayList<>(Arrays.asList(0, 2, 4)));
        edges.add(new ArrayList<>(Arrays.asList(1, 2, -4)));
        edges.add(new ArrayList<>(Arrays.asList(1, 3, 2)));
        edges.add(new ArrayList<>(Arrays.asList(2, 4, 3)));
        edges.add(new ArrayList<>(Arrays.asList(3, 4, 1)));

        int ans[] = bellman_ford(edges, v, src);

        System.out.println(Arrays.toString(ans));
    }
}
