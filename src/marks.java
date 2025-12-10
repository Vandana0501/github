import java.util.Scanner;

public class marks {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the marks:");
        int marks = sc.nextInt();
        if(marks>=90){
            System.out.println("distinction");
        }
        else if (marks>60) {
            System.out.println("first class");
        }
        else if (marks>30) {
            System.out.println("second class");
        }
        else if (marks>28) {
            System.out.println("just pass");
        }
        else{
            System.out.println("Fail");
        }
    }
}
