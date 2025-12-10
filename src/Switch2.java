import java.util.Scanner;

public class Switch2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the student marks from 1 to 100");
        int grade = sc.nextInt();
        switch (grade) {
            case 95:
                System.out.println("grade is A+");
                break;
            case 80:
                System.out.println("grade is A");
                break;
            case 75:
                System.out.println("grade is B+");
                break;
            case 60:
                System.out.println("grade is B");
                break;
            case 55:
                System.out.println("grade is c+");
                break;
            case 40:
                System.out.println("grade is C");
                break;
            case 35:
                System.out.println("grade is D");
                break;
            default:
                System.out.println("Student is fail");
                break;
        }
    }
}
