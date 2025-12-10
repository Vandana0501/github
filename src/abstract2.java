abstract class ab
{
    abstract void person(String name,int age);
}
class cd extends ab{
    void person(String name,int age)
    {
        System.out.println(name+" "+age);
    }
}

public class abstract2 {
    public static void main(String[] args) {
        cd obj=new cd(); //if it is constructor pass the value to here
        obj.person("vandana",22); // if it is method pass the value to here
    }
}
