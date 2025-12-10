class Java5 implements Runnable // Runnable is a interface // class to interface conversion need to declare keyword called implements
{
    public void run()
    {
        for (int i=0;i<5;i++)
        {
            System.out.println("java developers");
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
class react3 implements Runnable
{
    public void run()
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
public class MultiThread4 {
    public static void main(String[] args) {
        Java5 obj1=new Java5();
        react3 obj2=new react3();
        Thread t1=new Thread(obj1); // here we need to create a object for thread
        Thread t2=new Thread(obj2);
        t1.start();
        t2.start();
    }
}

