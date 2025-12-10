interface A2
{
    int a=30;   // variables
    static int b=20;  //object is not required for static key word
    final int c=12;
}
class demo8 implements A2 {

}
public class Interface2 {
    public static void main(String[] args) {
        demo8 obj=new demo8();
        System.out.println(obj.a);
        System.out.println(A2.b);
        System.out.println(obj.c);

    }
}
