import java.util.Scanner; // addition of two matrix

public class Arraymulti3
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of rows and columns of first matrix");
        int r1=sc.nextInt();
        int c1=sc.nextInt();
        System.out.println("enter the number of rows and columns for 2nd matrix");
        int r2=sc.nextInt();
        int c2=sc.nextInt();
        int[][] A=new int[r1][c1];
        int[][] B=new int[r2][c2];
        int[][] C=new int[r1][c2];
        System.out.println("enter the elements of 1st matrix");
        for (int i=0;i<r1;i++)
        {
            for (int j=0;j<c1;j++)
            {
                A[i][j]= sc.nextInt();
            }
        }
        System.out.println("enter the elements of 2nd matrix");
        for (int i=0;i<r2;i++)
        {
            for (int j=0;j<c2;j++)
            {
                B[i][j]= sc.nextInt();
            }
        }
        System.out.println("adding of two matrix");
        for (int i=0;i<r1;i++)
        {
            for (int j=0;j<c2;j++)
            {
                C[i][j]=A[i][j]+B[i][j];
            }
        }
        for (int i=0;i<r1;i++)
        {
            for (int j=0;j<c1;j++)
            {
                System.out.print(C[i][j]+" ");
            }
            System.out.println();
        }

    }
}
