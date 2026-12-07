import java.util.*;

public class G_23_Alien_Dictionary  // LC 269
{
    public static ArrayList<Integer> toposort(int v, ArrayList<ArrayList<Integer>> adj)
    {
        int indegree[] = new int[v];
        for (int i = 0; i < v; i++)
        {
            for (int it : adj.get(i))
            {
                indegree[it]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < v; i++)
        {
            if (indegree[i] == 0)
            {
                q.add(i);
            }
        }

        ArrayList<Integer> topo = new ArrayList<>();

        while (!q.isEmpty())
        {
            int node = q.poll();
            topo.add(node);

            for (int it : adj.get(node))
            {
                indegree[it]--;
                if (indegree[it] == 0)
                {
                    q.add(it);
                }
            }
        }

        return topo;
    }

    public static String Alien_Language(String[] words)
    {
        int n = words.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < 26; i++)
        {
            adj.add(new ArrayList<>());
        }

        boolean present[] = new boolean[26];

        for (String word : words)
        {
            for (char ch : word.toCharArray())
            {
                present[ch - 'a'] = true;
            }
        }
        int k = 0;
        for (int i = 0; i < 26; i++)
        {
            if (present[i] == true)
                k++;
        }

        for (int i = 0; i < n - 1; i++)
        {
            String s1 = words[i];
            String s2 = words[i + 1];

            int len = Math.min(s1.length(), s2.length());

            int ptr = 0;

            while (ptr < len)
            {
                if (s1.charAt(ptr) != s2.charAt(ptr))
                {
                    adj.get(s1.charAt(ptr) - 'a').add(s2.charAt(ptr) - 'a');
                    break;
                }

                ptr++;
            }

            if (ptr == len && s1.length() > s2.length())
            {
                return "";
            }
        }

        List<Integer> topo = toposort(26, adj);
        String ans = "";
        for (int it : topo)
        {
            if (present[it] == true)
            {
                ans = ans + (char) (it + 'a');
            }
        }

        // Cycle detection
        if (ans.length() != k)
        {
            return "";
        }

        return ans;

        /*
            Time Complexity: O(N * L + V + E)
            Space Complexity: O(V + E)

            Where:
            N = Number of words
            L = Maximum length of a word
            V = Number of characters (26 in your implementation)
            E = Number of edges in the graph
        */
    }

    public static void main(String[] args)
    {
        String words[] = { "wrt", "wrf", "er", "ett", "rftt" };

        System.out.println(Alien_Language(words));
    }
}
