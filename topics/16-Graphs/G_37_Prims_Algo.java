import java.util.ArrayList;
import java.util.PriorityQueue;

public class G_37_Prims_Algo
{
    public static int[][] Prims_MST(int v ,ArrayList<ArrayList<int[]>> adj)
    {
        int visited[] = new int[v];
        int ans[][] = new int[v-1][2];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        pq.add(new int[]{0,0,-1});
        int index = 0;

        while (!pq.isEmpty()) 
        {
            int temp[] = pq.poll();
            int node = temp[1];   
            int parent = temp[2];  

            if(visited[node] == 1)continue;  

            visited[node] = 1;
            if(node != 0)
            {
                ans[index][0] = parent;
                ans[index][1] = node;
                index++;
            }
            
            for (int it[] : adj.get(node)) 
            {
                int adjNode = it[0];
                int adjWt = it[1];
                
                pq.add(new int[]{adjWt,adjNode,node});
            }
        }
        return ans;
    }

    public static int Prims_Value(int v ,ArrayList<ArrayList<int[]>> adj)
    {
        int visited[] = new int[v];
        int ans = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        pq.add(new int[]{0,0,-1});

        while (!pq.isEmpty()) 
        {
            int temp[] = pq.poll();
            int wt = temp[0];
            int node = temp[1];   

            if(visited[node] == 1)continue;  

            visited[node] = 1;
            if(node != 0)
            {
                ans += wt;
            }
            
            for (int it[] : adj.get(node)) 
            {
                int adjNode = it[0];
                int adjWt = it[1];
                
                pq.add(new int[]{adjWt,adjNode,node});
            }
        }
        return ans;
    }

    /*
        Time Complexity: O(E log E)
        Space Complexity: O(V + E)
    */
    public static void main(String[] args)
    {
        int v = 5;

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < v; i++)
        {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(new int[] { 1, 2 });
        adj.get(1).add(new int[] { 0, 2 });

        adj.get(0).add(new int[] { 3, 6 });
        adj.get(3).add(new int[] { 0, 6 });

        adj.get(1).add(new int[] { 2, 3 });
        adj.get(2).add(new int[] { 1, 3 });

        adj.get(1).add(new int[] { 3, 8 });
        adj.get(3).add(new int[] { 1, 8 });

        adj.get(1).add(new int[] { 4, 5 });
        adj.get(4).add(new int[] { 1, 5 });

        adj.get(2).add(new int[] { 4, 7 });
        adj.get(4).add(new int[] { 2, 7 });

        System.out.println(Prims_Value(v, adj));

        int r[][] = Prims_MST(v, adj);

        for (int i = 0; i < r.length; i++)
        {
            System.out.println(r[i][0] + " - " + r[i][1]);
        }
        
    }
}
