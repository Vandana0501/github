class multi extends Thread  // thread class
{
    @Override
    public void run()  // method
    {
        System.out.println("thread 1");
    }
}
class multi1 extends Thread // thread class
{
    @Override
    public void run()  // method
    {
        System.out.println("thread 2");
    }
}

public class Multhithread1
{
    public static void main(String[] args)
    {
        Thread t1=new multi();
        t1.start();
        Thread t2=new multi1();
        t2.start();
    }
}
