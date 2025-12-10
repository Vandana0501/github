class outer2
{
    void demo()//inside the method
    {
        class inner2
        {
            void demo8()
            {
                System.out.println("hello this is method local inner class");
            }
        }
        inner2 obj=new inner2();
        obj.demo8();
    }

}
public class methodlocal1 {
    public static void main(String[] args) {
       outer2 obj2=new outer2();
       obj2.demo();

    }
}
