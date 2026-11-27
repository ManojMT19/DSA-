import java.util.ArrayList;

public class G_05_Count_Complete_Connectors
{
    public static void dfs(int n, ArrayList<ArrayList<Integer>> adj, boolean visited[], ArrayList<Integer> components, int edgeCount[])
    {
        visited[n] = true;
        components.add(n);
        edgeCount[0] += adj.get(n).size();

        for (Integer it : adj.get(n))
        {
            if (visited[it] == false)
            {
                visited[it] = true;
                dfs(it, adj, visited, components,edgeCount);
            }
        }
    }

    public static int No_of_Components_3(int V, int[][] edges) // LC 2685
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
        int count = 0;

        for (int i = 0; i < V; i++)
        {
            if (visited[i] == false)
            {
                ArrayList<Integer> component = new ArrayList<>();

                int edgeCount[] = new int[1];
                
                dfs(i, adj, visited, component, edgeCount);
                
                int vertices = component.size();

                int actualEdges = edgeCount[0] / 2;

                int expectedEdges = vertices * (vertices - 1) / 2;

                if (actualEdges == expectedEdges)
                {
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args)
    {
        int edges[][] = { { 0, 1 }, { 0, 2 },{1,2}, { 3, 4 } };
        
        int V = 6;

        System.out.println(No_of_Components_3(V, edges));


    }
}
