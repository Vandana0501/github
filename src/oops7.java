class Employee
{
    String Emp_name="Harsha";
    String Emp_id="Emp100";
    int Emp_salary=20000;
}
class Department
{
    String Dep_id="Dep2001";
    String Dep_name="computer science";
}
public class oops7 {
    public static void main(String[] args)
    {
        Employee e1=new Employee();
        Department d1=new Department();
        System.out.println("Employee name is:" +e1.Emp_name);
        System.out.println("Employee id is:" +e1.Emp_id);
        System.out.println("Employee salary is:" +e1.Emp_salary);
        System.out.println("Department id is:" +d1.Dep_id);
        System.out.println("Department name is:" +d1.Dep_name);


    }
}
