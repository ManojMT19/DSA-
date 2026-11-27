import java.util.ArrayList;

public class G_04_Connected_Components_2
{
    public static void dfs(int n, ArrayList<ArrayList<Integer>> adj, boolean visited[], ArrayList<Integer> components)
    {
        visited[n] = true;
        components.add(n);

        for (Integer it : adj.get(n))
        {
            if (visited[it] == false)
            {
                visited[it] = true;
                dfs(it, adj, visited, components);
            }
        }
    }

    public static ArrayList<ArrayList<Integer>> No_of_Components_2(int V, int[][] edges) // Geeks for Geeks
    {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= V; i++)
        {
            adj.add(new ArrayList<>());
        }

        for (int edge[] : edges)
        {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean visited[] = new boolean[V + 1];
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        for (int i = 0; i < V; i++)
        {
            if (visited[i] == false)
            {
                ArrayList<Integer> component = new ArrayList<>();
                dfs(i, adj, visited, component);
                result.add(component);
            }
        }
        return result;
    }


    public static void main(String[] args)
    {
        int edges[][] = { { 0, 1 }, { 2, 1 }, { 3, 4 } };
        int V = 5;

        ArrayList<ArrayList<Integer>> r = No_of_Components_2(V, edges);

        for (ArrayList<Integer> arrayList : r)
        {
            System.out.println(arrayList);
        }

    }

}