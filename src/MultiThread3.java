class Java3 extends Thread // Thread class
{
    public void run() // method in thread class by default method name is Run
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
class react1 extends Thread
{
    public void run() // whenever we use thread we need to call method name has run
    {
        for (int i=0;i<5;i++)
        {
            System.out.println("react developers");
            try
            {
                Thread.sleep(4000);
            }
            catch (Exception e)
            {
                System.out.println(e);
            }
        }
    }
}


public class MultiThread3 {
    public static void main(String[] args) {
        Java3 obj1=new Java3();
        react1 obj2=new react1();
        obj1.start(); // when we call the run method need to call start only
        obj2.start();

    }
}


