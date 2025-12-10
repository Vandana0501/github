class dog{
    String name="chinnu";
    int age=3;
    String color="browny";
}
class cow{
    String name="abc";
    String color="black";

}
public class oops4 {
    public static void main(String[] args) {
        dog obj=new dog();
        cow obj1=new cow();
        System.out.println("cow name is :"+obj1.name);
        System.out.println("cow color is :"+obj1.color);
        System.out.println("name is :"+obj.name);
        System.out.println("age is :"+obj.age);
        System.out.println("color is :"+obj.color);


    }
}
