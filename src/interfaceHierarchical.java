interface Bird
{
    void bird(String color, int age);
}
interface Bird2 extends Bird
{
    void duck(String color);
}
interface bird3 extends Bird
{
    void crow(String color);
}
class demo11 implements Bird
{
   public void bird(String color, int age)
   {
       System.out.println(color+ " "+age);
   }
    public void duck(String color)
    {
        System.out.println("bird color is :" +color);
    }
    public void crow(String color)
    {
        System.out.println("bird color is :"+color);
    }
}
public class interfaceHierarchical
{
    public static void main(String[] args)
    {
        demo11 obj=new demo11();
        obj.bird("black",3);
        obj.duck("white");
        obj.crow("black");
    }
}
