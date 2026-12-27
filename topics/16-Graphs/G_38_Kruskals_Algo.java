import java.util.ArrayList;
import java.util.Arrays;

class Edge
{
    int src, dest, wt;

    Edge(int src, int dest, int wt)
    {
        this.src = src;
        this.dest = dest;
        this.wt = wt;
    }
}

public class G_38_Kruskals_Algo
{
    public static int spanning_tree(int total_nodes, ArrayList<ArrayList<ArrayList<Integer>>> adj)
    {
        ArrayList<Edge> edges = new ArrayList<>();

        for (int i = 0; i < total_nodes; i++)
        {
            for (int j = 0; j < adj.get(i).size(); j++)
            {
                int adjNode = adj.get(i).get(j).get(0);
                int wt = adj.get(i).get(j).get(1);

                edges.add(new Edge(i, adjNode, wt));
            }
        }

        edges.sort((a, b) -> Integer.compare(a.wt, b.wt));

        Disjoint_Set ds = new Disjoint_Set(total_nodes);

        int mstWt = 0;
        int count = 0;

        for (Edge edge : edges)
        {
            int u = edge.src;
            int v = edge.dest;
            int wt = edge.wt;

            if (ds.findUltimateParent(u) != ds.findUltimateParent(v))
            {
                mstWt += wt;
                ds.unionByRank(u, v);
                count++;
            }

            if (count == total_nodes - 1)
            {
                break;
            }
        }

        return mstWt;
    }

    public static void main(String[] args)
    {
        int V = 5;

        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++)
        {
            adj.add(new ArrayList<>());
        }

        // Edge: 0 - 1, weight 2
        adj.get(0).add(new ArrayList<>(Arrays.asList(1, 2)));
        adj.get(1).add(new ArrayList<>(Arrays.asList(0, 2)));

        // Edge: 0 - 3, weight 6
        adj.get(0).add(new ArrayList<>(Arrays.asList(3, 6)));
        adj.get(3).add(new ArrayList<>(Arrays.asList(0, 6)));

        // Edge: 1 - 2, weight 3
        adj.get(1).add(new ArrayList<>(Arrays.asList(2, 3)));
        adj.get(2).add(new ArrayList<>(Arrays.asList(1, 3)));

        // Edge: 1 - 3, weight 8
        adj.get(1).add(new ArrayList<>(Arrays.asList(3, 8)));
        adj.get(3).add(new ArrayList<>(Arrays.asList(1, 8)));

        // Edge: 1 - 4, weight 5
        adj.get(1).add(new ArrayList<>(Arrays.asList(4, 5)));
        adj.get(4).add(new ArrayList<>(Arrays.asList(1, 5)));

        // Edge: 2 - 4, weight 7
        adj.get(2).add(new ArrayList<>(Arrays.asList(4, 7)));
        adj.get(4).add(new ArrayList<>(Arrays.asList(2, 7)));

        // Edge: 3 - 4, weight 9
        adj.get(3).add(new ArrayList<>(Arrays.asList(4, 9)));
        adj.get(4).add(new ArrayList<>(Arrays.asList(3, 9)));

        System.out.println(spanning_tree(V, adj));
    }
}
