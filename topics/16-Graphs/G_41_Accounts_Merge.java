import java.util.*;

class DisjointSet
{
    int[] parent;
    int[] rank;
    int[] size;

    DisjointSet(int n)
    {
        parent = new int[n + 1];
        rank = new int[n + 1];
        size = new int[n + 1];

        for (int i = 0; i <= n; i++)
        {
            parent[i] = i;
            rank[i] = 0;
            size[i] = 1;
        }
    }

    // Find Ultimate Parent with Path Compression
    int findUltimateParent(int node)
    {
        if (node < 0 || node >= parent.length)
        {
            throw new IllegalArgumentException("Invalid node: " + node);
        }

        if (node == parent[node])
        {
            return node;
        }

        parent[node] = findUltimateParent(parent[node]);

        return parent[node];
    }

    // Union by Rank
    void unionByRank(int u, int v)
    {
        int pu = findUltimateParent(u);
        int pv = findUltimateParent(v);

        if (pu == pv)
        {
            return;
        }

        if (rank[pu] < rank[pv])
        {
            parent[pu] = pv;
        } else if (rank[pv] < rank[pu])
        {
            parent[pv] = pu;
        } else
        {
            parent[pv] = pu;
            rank[pu]++;
        }
    }

    // Check whether two nodes belong to the same component
    boolean isConnected(int u, int v)
    {
        return findUltimateParent(u) == findUltimateParent(v);
    }
}

public class G_41_Accounts_Merge // LC 721
{
    public static List<List<String>> accountsMerge(List<List<String>> accounts)
    {
        int n = accounts.size();
        DisjointSet ds = new DisjointSet(n);
        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++)
        {
            for (int j = 1; j < accounts.get(i).size(); j++)
            {
                String mail = accounts.get(i).get(j);

                if (map.containsKey(mail) == false)
                {
                    map.put(mail, i);
                } else
                {
                    ds.unionByRank(i, map.get(mail));
                }
            }
        }

        ArrayList<ArrayList<String>> mergedMail = new ArrayList<>();

        for (int i = 0; i < n; i++)
        {
            mergedMail.add(new ArrayList<>());
        }

        for (Map.Entry<String, Integer> it : map.entrySet())
        {
            String mail = it.getKey();
            int node = ds.findUltimateParent(it.getValue());
            mergedMail.get(node).add(mail);
        }

        List<List<String>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++)
        {
            if (mergedMail.get(i).size() == 0)
                continue;

            Collections.sort(mergedMail.get(i));
            List<String> temp = new ArrayList<>();
            temp.add(accounts.get(i).get(0));

            for (String st : mergedMail.get(i))
            {
                temp.add(st);
            }

            ans.add(temp);
        }

        return ans;
    }

    public static void main(String[] args)
    {
        List<List<String>> accounts = new java.util.ArrayList<>(java.util.Arrays.asList(
                new java.util.ArrayList<String>(
                        java.util.Arrays.asList("John", "johnsmith@mail.com", "john_newyork@mail.com")),
                new java.util.ArrayList<String>(
                        java.util.Arrays.asList("John", "johnsmith@mail.com", "john00@mail.com")),
                new java.util.ArrayList<String>(java.util.Arrays.asList("Mary", "mary@mail.com")),
                new java.util.ArrayList<String>(java.util.Arrays.asList("John", "johnnybravo@mail.com"))));

                
        List<List<String>> res = new ArrayList<>();

        res = accountsMerge(accounts);

        for (List<String> list : res) 
        {
            for (String st : list) 
            {
                System.out.println(st+" ");    
            }
            System.out.println();
        }
        
    }
}
