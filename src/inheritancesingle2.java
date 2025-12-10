class dog2
{
    String color;
    dog2(String color)
    {
        this.color=color;
    }
    public void details()
    {
        System.out.println(color);
    }
}
class Babydog extends dog2
{
    String name;
    Babydog(String name,String color)
    {
        super(color);
        this.name=name;
    }
    public void bdetails()
    {
        System.out.println(name+" "+color);
    }
}
public class inheritancesingle2 {
    public static void main(String[] args) {
        Babydog obj=new Babydog("charli","browny");
        obj.bdetails();

    }
}
