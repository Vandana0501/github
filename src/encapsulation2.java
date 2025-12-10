class encap2
{
    private String name="vandhu";
    private String Clg_name="PES";
    private int roll_num=2251;
    private String branch="MCA";
    public void setName(String name2)
    {
        name=name2;
    }
    public void setClg_name(String clgName1)
    {
        Clg_name=clgName1;
    }
    public void setRoll_num(int rollNum)
    {
        roll_num=rollNum;
    }
    public void setBranch(String branch1)
    {
        branch=branch1;
    }
    public String getName()
    {
        return name;
    }
    public String getClg_name()
    {
        return Clg_name;
    }
    public int getRoll_num()
    {
        return roll_num ;
    }
    public String getBranch()
    {
        return branch;
    }

}

public class encapsulation2 {
    public static void main(String[] args) {
        encap2 obj=new encap2();
        obj.setName("varsha");
        obj.setClg_name("Amrita");
        obj.setRoll_num(2023);
        obj.setBranch("BCA");
        System.out.println(obj.getName()+" "+obj.getClg_name()+" "+obj.getRoll_num()+" "+obj.getBranch());

    }
}
