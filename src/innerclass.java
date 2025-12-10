class outer
{
    private class inner // almost inner class is private
    {
        public void innermethod()
        {
            System.out.println("inner class data");
        }
    }
    void details()
    {
        inner obj1=new inner();
        obj1.innermethod();
    }
}
public class innerclass {
    public static void main(String[] args) {
        outer obj=new outer(); // whenever class is private
        obj.details();

    }
}
