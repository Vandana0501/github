class Bank1
{
    public void HDFC(String name, String address) {
        System.out.println("Bank name :" + name + " " + "Bank address :" + address);
    }
    public void HDFC(String name,long acc_no,String IFSC,String address)
    {
        System.out.println("Bank name :" + name + " " + "Account number :" +acc_no+ " "+"IFSC CODE :"+IFSC + "Bank address :" +address);
    }
}
public class override5 {
    public static void main(String[] args) {
        Bank1 obj=new Bank1();
        obj.HDFC("canara bank",6557,"KA420420","chamrajnagar");
        obj.HDFC("SBI",1234567890,"MYS12345","chamrajnagar");
    }
}
