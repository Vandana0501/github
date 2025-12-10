interface v
{
    default int demo0(int a,int b) // default method
    {
        return a+b;
    }
    static void demo9() //static method
    {
        System.out.println("static method");
    }
}
class demo0 implements v{

}

public class interface3 {
    public static void main(String[] args) {
        demo0 obj=new demo0(); // when we have constructor parameter pass the value in object
        System.out.println(obj.demo0(6,9));
        v.demo9();

    }
}
