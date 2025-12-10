class person2
{
    String name1; int age1; String Reg_No1; long phone_no1; String Address1;
    person2(String name,int age,String Reg_No,long phone_no,String Address) // constructor
    {
        name1=name;
        age1=age;
        Reg_No1=Reg_No;
        phone_no1=phone_no;
        Address1=Address;
    }
    //methods
    public void Student_details()
    {
        System.out.println(name1+ " " +age1+ " "+Reg_No1+ " "+phone_no1+ " "+Address1);
    }
}
public class Constructor4 {
    public static void main(String[] args) {
        person2 obj=new person2("vandana",22,"Reg12345",12345678890l,"Mysuru");
        obj.Student_details();


    }
}
