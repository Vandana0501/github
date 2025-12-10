interface parent1
{
    void add(int a,int b);
}
interface vandu extends parent1
{
    void sub(int c,int d);
}
interface varsha extends vandu{
    void mul(int e,int f);
}
class manoj implements vandu,varsha {
    public void add(int a, int b) {
        System.out.println(a + b);
    }
    public void sub(int c, int d) {
        System.out.println(c - d);
    }
    public void mul(int e, int f) {
        System.out.println(e * f);
    }
}
public class interfaceh {
    public static void main(String[] args) {
        manoj obj=new manoj();
        obj.add(23,22);
        obj.sub(17,10);
        obj.mul(22,33);
    }
}



