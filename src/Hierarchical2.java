class car2
{
   String fuel_type;
   int seats;
   car2(String fuel_type,int seats)
   {
       this.fuel_type=fuel_type;
       this.seats=seats;
   }
   public void C1(){
       System.out.println(fuel_type+" "+seats);
   }
}
class benz extends car2{
    String car_name;
    String model2;
    int price2;
    benz(String car_name,String model2, int price2 , String fuel_type, int seats )
    {
        super(fuel_type,seats);
        this.car_name=car_name;
        this.model2=model2;
        this.price2=price2;
    }
    public void C2()
    {
        System.out.println(car_name+" "+model2+" "+price2+" "+fuel_type+" "+seats);
    }
}
class BMW extends car2{
    String color;
    String model1;
    long price1;
    BMW(String color,String model1, int price1, String fuel_type, int seats)
    {
        super(fuel_type,seats);
        this.color=color;
        this.model1=model1;
        this.price1=price1;
    }
    public void C3(){
        System.out.println(color+" "+model1+" "+price1+" "+fuel_type+" "+seats);

    }
}
public class Hierarchical2 {
    public static void main(String[] args) {
        benz obj=new benz("benz","KA20024",100000,"petrol",6);
        obj.C1();
        obj.C2();
        BMW obj1=new BMW("black","new123",10000,"petrol",9);
        obj1.C3();
        obj1.C1();
    }
}
