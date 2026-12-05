import java.util.LinkedList;
import java.util.Queue;

public class G_19_Detect_Cycle_using_Kahns_Algo
{
    public static boolean isCyclic(int v, int adj[][])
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

        for(int i = 0 ; i < v ; i++)
        {
            if(indegree[i] == 0)
            {
                q.add(i);
            }
        }

        int count = 0;
        while (!q.isEmpty()) 
        {
            int node = q.poll();
            count += 1;

            for(int adjNode : adj[node])
            {
                indegree[adjNode]--;
                if (indegree[adjNode] == 0) 
                {
                    q.add(adjNode);    
                }
            }
        }

        if(count == v)return false; // here if count < v we can say that it contains a cycle 

        return true;
    }

    public static void main(String[] args) 
    {
        int V1 = 4;
        int[][] cycle = { { 1 }, { 2 }, { 0, 3 }, {} };

        System.out.println(isCyclic(V1, cycle));

        int V2 = 4;
        int[][] NoCycle = { { 1, 2 }, { 3 }, { 3 }, {} };

        System.out.println(isCyclic(V2, NoCycle));
    }
}
