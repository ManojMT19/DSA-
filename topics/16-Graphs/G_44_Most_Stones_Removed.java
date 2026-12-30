import java.util.*;

public class G_44_Most_Stones_Removed
{
    public static int removeStones(int[][] stones) // LC 947
    {
        int n = stones.length;

        int maxRow = 0;
        int maxCol = 0;
        
        for (int i = 0; i < stones.length; i++) 
        {
            maxRow = Math.max(maxRow, stones[i][0]);
            maxCol = Math.max(maxCol, stones[i][1]);
        }

        Disjoint_Set ds = new Disjoint_Set(maxRow + maxCol + 1);
        // here we took +1 just for safety  reasons

        HashMap<Integer , Integer> map = new HashMap<>();
        for (int i = 0; i < stones.length; i++) 
        {
            int nodeRow = stones[i][0];
            int nodeCol = stones[i][1] + maxRow + 1;

            ds.unionBySize(nodeRow, nodeCol);
            map.put(nodeRow, 1);
            map.put(nodeCol, 1);
        }

        int count = 0 ;
        for(Map.Entry<Integer , Integer> it : map.entrySet())
        {
            if (ds.findUltimateParent(it.getKey()) == it.getKey()) 
            {
                count++; 
            }
        }
        return n - count;
    }

    public static void main(String[] args) 
    {
        // int[][] stones = new int[][]{{0, 0}, {0, 1}, {1, 0}, {1, 2}, {2, 1}, {2, 2}};

        int[][] stones = new int[][]{{0, 0}, {0, 2}, {1, 1}, {2, 0}, {2, 2}};
        System.out.println(removeStones(stones));
    }
}
