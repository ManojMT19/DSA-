public class G_16_Course_Schedule
{
    public static boolean dfs_check(int node, int adj[][], int visited[], int path_visited[])
    {
        visited[node] = 1;
        path_visited[node] = 1;

        for (int adjNode = 0; adjNode < adj.length; adjNode++)
        {
            if (adj[node][adjNode] == 1)
            {
                if (visited[adjNode] == 0)
                {
                    if (dfs_check(adjNode, adj, visited, path_visited))
                    {
                        return true;
                    }
                } else if (path_visited[adjNode] == 1)
                {
                    return true;
                }
            }
        }

        path_visited[node] = 0;
        return false;
    }

    public static boolean canFinish(int numCourses, int[][] prerequisites) // LC 207
    {
        int adj[][] = new int[numCourses][numCourses];

        for (int pair[] : prerequisites)
        {
            int course = pair[0];
            int prerequisite = pair[1];

            adj[prerequisite][course] = 1;
        }

        int visited[] = new int[numCourses];
        int path_visited[] = new int[numCourses];

        for (int i = 0; i < numCourses; i++)
        {
            if (visited[i] == 0)
            {
                if (dfs_check(i, adj, visited, path_visited))
                {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args)
    {
        int numCourses = 2;
        int[][] prerequisites = new int[][] { { 1, 0 } };

        System.out.println(canFinish(numCourses, prerequisites));

        int numCourses2 = 2;
        int[][] prerequisites2 = new int[][] { { 1, 0 }, { 0, 1 } };

        System.out.println(canFinish(numCourses2, prerequisites2));
    }
}
