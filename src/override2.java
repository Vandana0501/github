class parent
{
    public void mobile(String name, int RAM, String model, String version)
    {
        System.out.println("name:"+name+" "+"RAM:"+RAM+" "+"model:"+model+" "+"version:"+version);
    }
}
class child3 extends parent
{
    public void mobile(String name, int RAM, String model, String version)
    {
        System.out.println("mobile details....");
        System.out.println(" name  : "+name+"\n "+" RAM  : "+RAM+" \n"+" model : "+model+"\n "+"version: "+version);
    }
    public void laptop(String name, int RAM, String model, String version)
    {
        System.out.println("laptop details...");
        System.out.println(" name  : "+name+"\n "+" RAM  : "+RAM+"\n "+" model : "+model+"\n "+"version: "+version);
    }
}
public class override2 {
    public static void main(String[] args) {
        child3 obj=new child3();
        obj.mobile("oppo",6,"CPH2127","oppo12");
        obj.laptop("DESKTOP-U0S5N97",8,"Windows 10 Pro","22H2");

    }
}
