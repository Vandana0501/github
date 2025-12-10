class j1 {
    public double intrest(int p, double r)// principle value and rate
    {
        return p * r / 100;
    }

    public double intrest(int p, double r, int t)//principle value,rate and time
    {
        return p * r * t / 10;
    }
}
public class overloading4 {
    public static void main(String[] args) {
        j1 obj=new j1();
        System.out.println(obj.intrest(12,33));
        System.out.println(obj.intrest(23,44,8));
    }

    }

