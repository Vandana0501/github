class college
{
    String clg_name;
    String clg_loc;
    college(String clg_name, String clg_loc)
    {
        this.clg_name=clg_name;
        this.clg_loc=clg_loc;
    }
    public void c1()
    {
        System.out.println(clg_loc+" "+clg_name);
    }
}
class department extends college
{
    String dep_name;
    String dep_id;
    department(String dep_name,String dep_id, String clg_name, String clg_loc){
        super(clg_name,clg_loc);
        this.dep_name=dep_name;
        this.dep_id=dep_id;
    }
    public void c2()
    {
        System.out.println(clg_name+" "+clg_loc+" "+dep_name+" "+dep_id);
    }
}
class student extends department
{
    String stu_name;
    int stu_roll;
    student(String stu_name,int stu_roll,String dep_name, String dep_id, String clg_name,String clg_loc)
    {
        super(dep_name,dep_id,clg_name,clg_loc);
        this.stu_name=stu_name;
        this.stu_roll=stu_roll;
    }
    public void c3()
    {
        System.out.println(stu_name+" "+stu_roll+" "+clg_name+" "+clg_loc+" "+dep_name+" "+dep_id);
    }
}

public class Multilevel3 {
    public static void main(String[] args) {
        student obj=new student("vandana",12334,"mca","mca002","pes","mandya");
        obj.c3();

    }
}
