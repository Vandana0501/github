public class Exceptionhandle1
{
    public static void main(String[] args)
    {
        int a=9;
        int b=0; // when denomimnator is 0 use exception
        try{
            int c = a / b;
            System.out.println(c);
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}
