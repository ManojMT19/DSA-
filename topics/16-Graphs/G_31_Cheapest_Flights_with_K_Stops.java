import java.util.*;

public class G_31_Cheapest_Flights_with_K_Stops  // LC 787
{ 
    public static int findCheapestPrice(int n, int[][] flights, int src, int destination, int k) 
    {
        int v = flights.length;
        ArrayList<ArrayList<int[]>>  adj = new ArrayList<>();
        
        for (int i = 0; i < n; i++) 
        {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < v; i++) 
        {
            adj.get(flights[i][0]).add(new int[]{flights[i][1] , flights[i][2]});
        }

        Queue<int[]> q = new LinkedList<>();
        // Important we r doing wrt stops by giving priority to stops first then cost to reach destination

        //intentionally we r using Queue , if we use PQ we fail

        q.add(new int[]{0,src,0});
        int dist[] = new int[n];

        for (int i = 0; i < n; i++) 
        {
            dist[i] = (int)1e9;
        }

        dist[src] = 0;

        while (!q.isEmpty()) 
        {
            int temp[] = q.remove();
            int stops = temp[0];
            int node = temp[1];
            int cost = temp[2];
            
            if(stops > k) continue;

            for(int it[] : adj.get(node))
            {
                int adjNode = it[0];
                int edW = it[1];

                if(cost + edW < dist[adjNode] && stops <= k)
                {
                    dist[adjNode] = cost + edW;
                    q.add((new int[]{stops+1 , adjNode , cost+edW}));
                }
            }
        }

        if (dist[destination] == (int)(1e9)) return -1; 
        return dist[destination];
    }
    public static void main(String[] args)
    {
        int n = 4;
        int[][] flights = new int[][] { { 0, 1, 100 }, { 1, 2, 100 }, { 2, 0, 100 }, { 1, 3, 600 }, { 2, 3, 200 } };
        int src = 0;
        int destination = 3;
        int k = 1;

        System.out.println(findCheapestPrice(n, flights, src, destination, k));
    
    }

}