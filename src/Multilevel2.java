class vehicle1 {
    String color2;
    vehicle1(String color2)
    {
        this.color2 = color2;
    }

    public void V_details() {
        System.out.println(color2);
    }
}

    class car1 extends vehicle1 {
        String regno;
        double price;
        car1(String regno , double price , String color2)
        {
            super(color2);
            this.regno=regno;
            this.price=price;
        }
        public void C_details()
        {
            System.out.println(color2+" "+regno+" "+price);
        }
    }

    class bike1 extends car1
    {
        String name;
        bike1(String name,String regno , double price , String color2)
        {
            super(regno,price,color2);
            this.name=name;

        }
        public void b_details()
        {
            System.out.println(name+" "+regno+" "+price+" "+color2);
        }
    }

public class Multilevel2 {
    public static void main(String[] args) {
        bike1 obj=new bike1("KTM","KA0501",422000,"orange");
        obj.b_details();
    }
}
