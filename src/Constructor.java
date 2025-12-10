class A
{
    A()  // constructor without parameter or also no argument constructor
    {
        System.out.println("hello");
    }
    A(int a) // constructor with parameter
    {
        System.out.println(a); 
    }
    A(int a, int b) // constructor with multiple parameters
    {
        System.out.println(a+" "+b);
    }
}
public class Constructor {
    public static void main(String[] args) {
        A obj=new A();
        A obj1=new A( 3);
        A obj2=new A(11,12 );

    }
}
