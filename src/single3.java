class cat1
{
    String name1;
    String color1;
    cat1(String name,String color) //constructor
    {
        this.name1=name;
        this.color1=color;
    }
    public void cdetails() //methods
    {
        System.out.println(name1+" "+color1);
    }
}
class childcat extends cat1{
    int age1;
    childcat(String name,String color,int age) // constructor
    {
        super(name,color);
        this.age1=age;
    }
    public void chdetails()
    {
        System.out.println(name1+" "+color1+" "+age1);
    }

}
public class single3 {
    public static void main(String[] args) {
        childcat obj=new childcat("charli","white",3);
        obj.chdetails();

    }
}
