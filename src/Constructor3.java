class person1
{
    String name1 ; int age1;
    person1(String name,int age)//constructor
    {
        name1=name;
        age1=age;
    }
    public void details() // methods
    {
        System.out.println(name1+" "+age1);
    }
}

public class Constructor3 {
    public static void main(String[] args) {
        person1 obj=new person1("vandana",22);
        obj.details();

    }
}
