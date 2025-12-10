import java.util.Scanner;

public class Arithmetic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a value");
        int a=sc.nextInt();
        System.out.println("enter b value");
        int b=sc.nextInt();
        System.out.println("addition"+(a+b));
        System.out.println("subtraction"+(a-b));
        System.out.println("multiplication"+(a*b));
        System.out.println("division"+(a/b));
        System.out.println("modul"+(a%b));
        System.out.println("increment"+(b++));
        System.out.println("decrement"+(--a));
        System.out.println("decrement"+(a--));
        System.out.println("increment"+(++b));

    }
}
