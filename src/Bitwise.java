import java.util.Scanner;

public class Bitwise {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a value");
        int a=sc.nextInt();
        System.out.println("enter b value");
        int b=sc.nextInt();
        System.out.println(a&b); // and
        System.out.println(a|b); // OR
        System.out.println(a^b); // XOR
        System.out.println(~a); //compliment
        System.out.println(a<<2); // left shift
        System.out.println(a>>2); // right shift
    }
}
