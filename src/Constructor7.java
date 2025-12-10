class Tatastrive
{
    String Course_name1;
    String batch_no1;
    String duration1;
    Tatastrive(String Course_name,String batch_no,String duration){
        Course_name1=Course_name;
        batch_no1=batch_no;
        duration1=duration;

    }
    public void Ts_details(String address, long phone_no)
    {
        System.out.println("Tatastrive details...");
        System.out.println("course = "+Course_name1+" "+"batch number = "+batch_no1+" " +"duration = "+duration1);
    }
}
public class Constructor7 {
    public static void main(String[] args) {
        Tatastrive obj=new Tatastrive("java","JFSJD0001","16weeks");
        obj.Ts_details("veerannapalya banglore",9087654321l);

    }
}
