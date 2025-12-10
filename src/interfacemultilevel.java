interface v3
{
 void mul(int a,int b) ;
}
interface v4 extends v3
{
    void div(int c, int d);

}
class demo3 implements v4
{
    public void mul(int a, int b) {
        System.out.println(a * b);
    }

    public void div(int c, int d)
    {
        System.out.println(c / d);
    }
}

    public class interfacemultilevel {
        public static void main(String[] args){
            demo3 obj = new demo3();
            obj.mul(5, 5);
            obj.div(22, 15);
        }
    }

