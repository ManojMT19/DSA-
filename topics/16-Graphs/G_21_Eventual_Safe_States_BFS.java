import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class G_21_Eventual_Safe_States_BFS
{
    public static List<Integer> eventualSafeNodes(int[][] graph)     // LC 802
    {
        int v = graph.length;

        int indegree[] = new int[v];
        ArrayList<ArrayList<Integer>> adjRev = new ArrayList<>();

        for (int i = 0; i < v; i++) 
        {
            adjRev.add(new ArrayList<>());
        }

        for (int i = 0; i < v; i++)
        {
            for (int adjNode : graph[i])
            {
                adjRev.get(adjNode).add(i);
                indegree[i]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        ArrayList<Integer> safeNode = new ArrayList<>();

        for (int i = 0; i < v; i++)
        {
            if (indegree[i] == 0)
            {
                q.add(i);
            }
        }

        while (!q.isEmpty()) 
        {
            int node = q.poll();
            
            safeNode.add(node);

            for(int it : adjRev.get(node))
            {
                indegree[it]--;
                if(indegree[it] == 0)
                {
                    q.add(it);
                }
            }
        }

        Collections.sort(safeNode);

        return safeNode;
    }

    public static void main(String[] args) 
    {
        int[][] graph = new int[][]{{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}};
        
        System.out.println(eventualSafeNodes(graph));
    }
}
