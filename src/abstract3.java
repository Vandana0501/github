abstract class dummy
{
    String name;
    dummy(String name)
    {
        this.name=name;
    }
    abstract void detailss();
}
class DD extends dummy
{
    String name;
    DD(String name) // constructor
    {
        super(name);
        this.name=name;

    }
    void detailss(){
        System.out.println(name);
    }
}


public class abstract3 {
    public static void main(String[] args) {
        DD obj=new DD("vandana");
        obj.detailss();

    }
}
