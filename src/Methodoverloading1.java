class java2
{
   public void add(int a, int b)//methods
   {
       System.out.println(a+b);
   }
   public void add(int a,int b,int c) // methods
   {
       System.out.println(a+b+c);
   }
}
public class Methodoverloading1 {
    public static void main(String[] args) {
        java2 obj=new java2();
        obj.add(2,6);
        obj.add(4,6,8);

    }
}
