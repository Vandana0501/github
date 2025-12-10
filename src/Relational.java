import java.util.Scanner;

public class Relational {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a value");
        int a=sc.nextInt();
        System.out.println("enter b value");
        int b=sc.nextInt();
        System.out.println(a==b); // equal to
        System.out.println(a!=b); // not equal
        System.out.println(a>b); // greater than
        System.out.println(a<b); // less than
        System.out.println(a>=b); // greater than or equal to

    }
}
