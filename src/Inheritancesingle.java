class B // parent class
{
    public void demo1() // this is a methods and name
    {
        System.out.println("hello parent");
    }
}
class C extends B // child class
{
    public void demo2()
    {
        System.out.println("hello child and parent");
    }
}

public class Inheritancesingle {
    public static void main(String[] args) {
        B obj1=new B();
        C obj=new C();
        obj.demo1();
        obj.demo2();

    }
}
