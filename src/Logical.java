import java.util.Scanner;

public class Logical {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a value");
        int a=sc.nextInt();
        System.out.println("enter b value");
        int b=sc.nextInt();
        System.out.println(a>b && a==0); // logical and
        System.out.println(a<=2 || b>a); // logical OR
        System.out.println(a<=2 || b>a); //

    }
}
