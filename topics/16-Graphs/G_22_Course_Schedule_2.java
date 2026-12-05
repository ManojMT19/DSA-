import java.util.*;

public class G_22_Course_Schedule_2
{
    public static int[] findOrder(int numCourses, int[][] prerequisites)  // LC 210
    {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) 
        {
            adj.add(new ArrayList<>());
        }

        for (int pair[] : prerequisites)
        {
            int course = pair[0];
            int prerequisite = pair[1];

            adj.get(prerequisite).add(course);
        }

        int indegree[] = new int[numCourses];

        for (int i = 0; i < numCourses; i++)
        {
            for(int adjNode : adj.get(i))
            {
                indegree[adjNode]++;
            }
            
        }

        Queue<Integer> q = new LinkedList<>();
        int list[] = new int[numCourses];

        for (int i = 0; i < numCourses; i++)
        {
            if (indegree[i] == 0)
            {
                q.add(i);
            }
        }

        int index = 0;
        while (!q.isEmpty())
        {
            int node = q.poll();
            list[index++] = node;

            for (int adjNode : adj.get(node))
            {
                indegree[adjNode]--;
                if (indegree[adjNode] == 0)
                {
                    q.add(adjNode);
                }
            }
        }

        if (index == numCourses)
        {
            return list;
        }

        return new int[0];
    }

    public static void main(String[] args)
    {
        int numCourses = 4;
        int[][] prerequisites = new int[][] { { 1, 0 }, { 2, 0 }, { 3, 1 }, { 3, 2 } };

        int r[] = findOrder(numCourses, prerequisites);

        for (int i : r)
        {
            System.out.print(i + " ");
        }
    }
}
