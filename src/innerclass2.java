class outer1
{
    private int age=18; //whenever the variable is private
    public class inner1
    {
        int getvalue()
        {
            return age;
        }
    }
}
public class innerclass2 {
    public static void main(String[] args) {
        outer1 obj1=new outer1();
        outer1.inner1 obj2=obj1.new inner1();//whenever the variable is private fallow this syntax
        System.out.println(obj2.getvalue());

    }
}
