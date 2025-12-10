public class Trianglereverse {
    public static void main(String[] args) {
        int n=7;
        for (int i=n; i>=1; i--)
        {
            for (int j=1; j<=i; j++)
            {
                if (i==n || j==1 || i==j) //row , column,diagonal
                {
                    System.out.print(" * ");
                }
                else
                {
                    System.out.print("   ");
                }

            }
            System.out.println();

        }
    }
}
