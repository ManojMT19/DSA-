import java.util.*;

public class G_01_BFS  // this is for 1 based index
{
    public static ArrayList<Integer> bfs(int n , ArrayList<ArrayList<Integer>> adj)
    {
        ArrayList<Integer> bfs = new ArrayList<>();
        boolean visited[] = new boolean[n+1];
        Queue<Integer> q = new LinkedList<>();
       
        visited[0] = true;
        q.add(0);

        while (!q.isEmpty()) 
        {
            int node = q.poll();
            bfs.add(node);
            
            for(Integer it : adj.get(node))
            {
                if(visited[it] == false)
                {
                    visited[it] = true;
                    q.add(it);
                }
            }
        }
        
        return bfs;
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