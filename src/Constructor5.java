class vehicle
{
    String name1;
    String Reg_no1;
    int price1;
    vehicle(String name,String Reg_no,int price) // constructors
    {
        name1=name;
        Reg_no1=Reg_no;
        price1=price;
    }
    //methods
    public void vehicle_details(String color)
    {
        System.out.println(name1+ "\n" +Reg_no1+ "\n"+price1+ "\n" +color);
    }
}

public class Constructor5 {
    public static void main(String[] args) {
        vehicle obj=new vehicle("KTM","KA10HH1992",322000);
        obj.vehicle_details("Black");
    }
}
