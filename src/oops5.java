class car
{
    String name="Audi";
    int price=1000000;
    String color="white";
    int model=2020;
    String Reg_num="KA102251"; // combination of alphabets and numbers use string
}
class bike{
    String name="bullet";
    int price=400000;
    String color="white";
}
public class oops5 {
    public static void main(String[] args) {
        car obj=new car();
        bike obj1=new bike();
        System.out.println("car name is:"+obj.name+ "  "+"car price is:"+obj.price+ "  "+ "car color is:"+obj.color+ "  "+"car model is:"+obj.model+"  "+"car registration number is:"+obj.Reg_num);
        System.out.println("bike name is:"+obj1.name+"  "+"bike price is:"+obj1.price+"  "+"bike color is:"+obj1.color);

    }
}
