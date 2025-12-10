class PES{
    String college_name="pes college of engineering";
    int student_id= 2024;
    String student_name="vandana";
    int student_age=22;
    String Student_branch="MCA";
    long phone_number=931245689l;
    float height=5.2f;

}
public class oops3 {
    public static void main(String[] args) {
        PES obj=new PES();
        System.out.println("college name is :"+ obj.college_name);
        System.out.println("student id is :"+ obj.student_id);
        System.out.println("student name is :"+ obj.student_name);
        System.out.println("student age is :"+ obj.student_age);
        System.out.println("student branch is :"+ obj.Student_branch);
        System.out.println("phone number is :"+ obj.phone_number);
        System.out.println("height is :"+ obj.height);

    }
}
