import java.util.Arrays;

public class G_35_Floyd_Warshals
{
    public static void floyd_warshalls(int matrix[][])
    {
        int n = matrix.length;

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (matrix[i][j] == -1)
                {
                    matrix[i][j] = (int) (1e9);
                }
                if (i == j)
                    matrix[i][j] = 0;
            }
        }

        for (int k = 0; k < n; k++)
        {
            for (int i = 0; i < n; i++)
            {
                for (int j = 0; j < n; j++)
                {
                    matrix[i][j] = Math.min(matrix[i][j], matrix[i][k] + matrix[k][j]);
                }
            }
        }

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                if (matrix[i][j] == (int) (1e9))
                {
                    matrix[i][j] = -1;
                }
            }
        }
        // TC = O(n^3)
        // SC = O(n^2)
    }

    public static void main(String[] args)
    {
        int matrix[][] = { { 0, 2, -1, 6, -1 }, { -1, 0, 3, -1, -1 }, { 4, -1, 0, 1, 5 }, { -1, -1, -1, 0, 2 },
                { 1, -1, -1, -1, 0 } };

        floyd_warshalls(matrix);

        for (int i = 0; i < matrix.length; i++)
        {
            System.out.println(Arrays.toString(matrix[i]));
        }

    }
}
