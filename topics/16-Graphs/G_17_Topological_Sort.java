import java.util.ArrayList;
import java.util.Stack;

public class G_17_Topological_Sort
{
    // This can be applied only in DAG - Directed Acyclic Graph
    
    public static void dfs(int node, int visited[], Stack<Integer> st, int adj[][])
    {
        visited[node] = 1;
        for (int adjNode : adj[node])
        {
            if (visited[adjNode] != 1)
            {
                dfs(adjNode, visited, st, adj);
            }
        }
        st.push(node);
    }

    public static ArrayList<Integer> topological_sort(int v, int adj[][])  // this uses DFS
    {
        int visited[] = new int[v];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < v; i++)
        {
            if (visited[i] != 1)
            {
                dfs(i, visited, st, adj);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        while (!st.isEmpty())
        {
            ans.add(st.pop());
        }

        return ans;
    }

    // Instead of using stack we can use another ArrayList n at last we can reverse n submit the same list

    public static void main(String[] args)
    {
        int v = 6;
        int adj[][] = { {}, {}, { 3 }, { 1 }, { 0, 1 }, { 0, 2 } };

        ArrayList<Integer> result = topological_sort(v, adj);
        System.out.println(result);
    }

}
