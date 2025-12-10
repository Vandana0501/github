class overloading{
    public int area(int s) //area of square
    {
        return s*s;
    }
    public int area(int l, int b) // area of rectangle
    {
        return l*b;
    }
    public double area(double r) // area of circle
    {
        return 3.14*r*r; //pi r square
    }
}

public class Methodoverloading2 {
    public static void main(String[] args) {
        overloading obj=new overloading();
        System.out.println("area of square :" +obj.area(4));
        System.out.println("area of rectangle:"+obj.area(4,9));
        System.out.println("area of circle: "+obj.area(2.1));
    }
}
