
import java.util.Scanner;

public class practical3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int r, c;

        System.out.println("Enter number of rows and columns:");
        r = sc.nextInt();
        c = sc.nextInt();

        int[][] arr1 = new int[r][c];
        int[][] arr2 = new int[r][c];
        int[][] add = new int[r][c];
        int[][] mul = new int[r][c];

        // Input Array 1
        System.out.println("Enter Array1 Elements:");

        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                arr1[i][j] = sc.nextInt();
            }
        }

        // Input Array 2
        System.out.println("Enter Array2 Elements:");

        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                arr2[i][j] = sc.nextInt();
            }
        }

        // Matrix Addition
        System.out.println("===== Addition =====");

        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                add[i][j] = arr1[i][j] + arr2[i][j];

                System.out.print(add[i][j] + " ");
            }

            System.out.println();
        }

        // Matrix Multiplication
        System.out.println("===== Multiplication =====");

        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                mul[i][j] = 0;

                for (int k = 0; k < c; k++)
                {
                    mul[i][j] = mul[i][j] +
                                 arr1[i][k] * arr2[k][j];
                }

                System.out.print(mul[i][j] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
