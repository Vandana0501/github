import java.util.Scanner;

public class Evennumbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number from 1 to 10 ");
        int n=sc.nextInt();
        int i=10;
        do {
            System.out.println(i);
            i--;
        } while (i>=1);
    }
}
