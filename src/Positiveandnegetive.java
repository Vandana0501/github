import java.util.Scanner;

public class Positiveandnegetive {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a value");
        int num=sc.nextInt();
        if(num>10){
            System.out.println("positive");
        }
        else{
            System.out.println("negative ");
        }
    }
}
