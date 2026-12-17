import java.util.*;

public class G_32_Min_Multiplication_To_Reach_End
{
    public static int min_Multiplications(ArrayList<Integer> list, int start, int end) // GFG
    {
        int MOD = (int) 1e5;
        Queue<int[]> q = new LinkedList<>();
        boolean visited[] = new boolean[100000];
        q.add(new int[] { start, 0 });
        visited[start] = true;

        while (!q.isEmpty())
        {
            int num = q.peek()[0];
            int count = q.peek()[1];
            q.poll();

            if (num == end)
                return count;

            for (int i = 0; i < list.size(); i++)
            {
                int temp = (num * list.get(i)) % MOD;
                if (visited[temp] != true)
                {
                    visited[temp] = true;
                    q.add(new int[] { temp, count + 1 });
                }
            }
        }
        return -1;

        // M = list.size() (number of multipliers)
        // TC = O(M * 10000)
        // SC = O(10000)
    }

    public static void main(String[] args)
    {
        int start = 3;
        int end = 84;

        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(7);

        System.out.println(min_Multiplications(list, start, end));
    }
}
