interface A1
{
  void great();
}
class demo5 implements A1{
    public void great()
    {
        System.out.println("interface in java");
    }
}

public class Interface1 {
    public static void main(String[] args) {
        demo5 obj=new demo5();
        obj.great();

    }
}
