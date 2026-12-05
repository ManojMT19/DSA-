import java.util.*;

public class G_18_Kahns_Algorithm
{
    public static int[] topological_sort(int v, int adj[][]) // this uses BFS
    {
        int indegree[] = new int[v];

        for (int i = 0; i < v; i++) 
        {
            for(int adjNode : adj[i])
            {
                indegree[adjNode]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        int list[] = new int[v];

        for(int i = 0 ; i < v ; i++)
        {
            if(indegree[i] == 0)
            {
                q.add(i);
            }
        }

        int index = 0;
        while (!q.isEmpty()) 
        {
            int node = q.poll();
            list[index++] = node;

            for(int adjNode : adj[node])
            {
                indegree[adjNode]--;
                if (indegree[adjNode] == 0) 
                {
                    q.add(adjNode);    
                }
            }
        }

        return list;
    }

    public static void main(String[] args)
    {
        int v = 6;
        int adj[][] = { {}, {}, { 3 }, { 1 }, { 0, 1 }, { 0, 2 } };

        int result[] = topological_sort(v, adj);
        
        for (int i : result) 
        {
            System.out.print(i+" ");
        }
    }
}
