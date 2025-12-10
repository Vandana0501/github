abstract class demo //abstract class
{
    abstract void display(); //abstract method
    abstract void show();
    void java() //normal method
    {
       System.out.println("noraml method");
    }
}
class demo1 extends demo{
    void display(){
        System.out.println("abstract class and method");
    }
    void show(){
        System.out.println("welcome developer");
    }
}


public class avstract1 {
    public static void main(String[] args) {
        demo1 obj=new demo1();
        obj.display();
        obj.show();
        obj.java(); // parent normal method
    }
}
