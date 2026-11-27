import java.util.*;

public class G_02_DFS   // this is for 1 based index
{
    public static void dfs_func(int node , boolean visited[] , ArrayList<ArrayList<Integer>> adj , ArrayList<Integer> dfs_list)
    {
        visited[node] = true;
        dfs_list.add(node);

        for(Integer it : adj.get(node))
        {
            if(visited[it] == false)
            {
                dfs_func(it, visited, adj, dfs_list);
            }
        }

    }
    public static ArrayList<Integer> DFS_of_Graph(int n , ArrayList<ArrayList<Integer>> adj)
    {
        ArrayList<Integer> dfs_List = new ArrayList<>();
        boolean visited[] = new boolean[n+1];
       
        dfs_func(1 , visited , adj , dfs_List);

        return dfs_List;
    }

    /*
        1. Time Complexity – O(V + E)
            - V: Every vertex is visited once.
            - E: Every edge is explored once from each endpoint (twice overall in an undirected graph).
            Therefore, (O(V+2E)=O(V+E)).
        2. Space Complexity – O(V)
            BFS:
            - Visited array: O(V)
            - Queue: O(V) maximum.
            DFS:
            - Visited array: O(V)
            - Recursion stack: O(V) maximum.
        Important for exams
            - BFS: TC = O(V + E), SC = O(V).
            - DFS: TC = O(V + E), SC = O(V).
    */

}
