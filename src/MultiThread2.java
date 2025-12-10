class Java2
{
    public void demo()
    {
        for (int i=0;i<5;i++)
        {
            System.out.println("java developer");
            try
            {
                Thread.sleep(2000);
            }
            catch (Exception e)
            {
                System.out.println(e);
            }
        }
    }
}
class react
{
    public void demo() // method
    {
        for (int i=0;i<5;i++)
        {
            System.out.println("react developers");
            try
            {
                Thread.sleep(2000);
            }
            catch (Exception e)
            {
                System.out.println(e);
            }
        }
    }
}


public class MultiThread2 {
    public static void main(String[] args) {
        Java2 obj1=new Java2();
        react obj2=new react();
        obj1.demo();
        obj2.demo();

    }
}

