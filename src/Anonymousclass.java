abstract class demo32 // through interface or abstract we can create class
{
    abstract void add(int a,int b);
}
public class Anonymousclass
{
    public void add(int a,int b)
    {

    }
    public static void main(String[] args)
    {
        Anonymousclass obj=new Anonymousclass()
        {
            public void add(int a,int b)
            {
                System.out.println(a+b);
            }
        };
obj.add(20,10);
    }
}
