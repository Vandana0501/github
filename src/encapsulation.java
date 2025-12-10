class encap1
{
    private String name="vandana";
    private int age=22;
    public void setName(String name1) // set method is used for modify the data
    {
        name=name1;
    }
    public void setAge(int age1)
    {
        age=age1;
    }
    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }
}

public class encapsulation {
    public static void main(String[] args) {
        encap1 obj=new encap1();
        obj.setName("varsha");
        obj.setAge(19);
        System.out.println(obj.getName()+" "+obj.getAge());
    }
}
