class a1
{
    public void mobile()
    {
        System.out.println("nokia c1");
    }
}
class b1 extends a1
{
    @Override
    public void mobile()
    {
        System.out.println(("OppoA53"));
    }
}
public class overriding1 {
    public static void main(String[] args) {
        b1 obj=new b1();
        obj.mobile();

    }
}
