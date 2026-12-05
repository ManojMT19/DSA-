import java.util.ArrayList;
import java.util.List;

public class G_20_Eventual_Safe_States_DFS
{
    public static boolean dfs_check(int node, int adj[][], int visited[], int path_visited[],int check[])
    {
        visited[node] = 1;
        path_visited[node] = 1;
        check[node] = 0;

        for (int it : adj[node])
        {
            if (visited[it] == 0)// if node is not visited
            {
                if (dfs_check(it, adj, visited, path_visited,check) == true)
                {
                    return true;
                }
            } else if (path_visited[it] == 1)// if node is already visited in the same path
            {
                return true;
            }
        }

        check[node] = 1;
        path_visited[node] = 0;
        return false;
    }

    public static List<Integer> eventualSafeNodes(int[][] graph)  // LC 802
    {
        int V = graph.length;
        int visited[] = new int[V];
        int pasthVis[] = new int[V];
        int check[] = new int[V];

        for (int i = 0; i < V; i++)
        {
            if (visited[i] == 0)
            {
                dfs_check(i, graph, visited, pasthVis, check);
                
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for (int j = 0; j < V; j++) 
        {
            if(check[j] == 1)
            {
                ans.add(j);
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[][] graph = new int[][]{{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}};

        System.out.println(eventualSafeNodes(graph));
    }
}
