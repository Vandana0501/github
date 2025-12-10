import java.util.Scanner;

public class swapingof2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("before swapping: ");
        int  a = sc.nextInt();
        int  b = sc.nextInt() ;
        int temp=0;
        temp=a;
        a=b;
        b=temp;
        System.out.println("after swapping :"+a+" "+b );

    }
}
