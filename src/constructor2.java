import java.util.Scanner;

class Number {
    public int sub(int a, int b) {
        return a - b;
    }

    public int add(int a, int b) {
        return a + b;
    }

    public int mul(int a, int b) {
        return a * b;
    }

    public int div(int a, int b) {
        return a / b;
    }
}


public class constructor2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value for a : ");
        int a=sc.nextInt();
        System.out.println("enter the value for b : ");
        int b=sc.nextInt();
        Number obj=new Number();
        System.out.println("Subtraction: "+obj.sub(a,b));
        System.out.println("Addition: "+obj.add(a,b));
        System.out.println("Multiplication: "+obj.mul(a,b));
        System.out.println("division "+obj.div(a,b));



    }
}
