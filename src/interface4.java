interface v1 // parent 1        // multiple interface
{
   void add(int a,int b);
}
interface v2 // parent2
{
    void sub(int c,int d);
}
class demo10 implements v1,v2 //child
{
    public void add(int a,int b)
    {
        System.out.println(a+b);
    }
    public void sub(int c,int d)
    {
        System.out.println(c-d);
    }
}


public class interface4 {
    public static void main(String[] args) {
        demo10 obj=new demo10();
        obj.add(6,10);
        obj.sub(10,5);

    }
}
