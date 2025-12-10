import java.io.FileInputStream;

public class FileReader2
{
    public static void main(String[] args)
    {
        try(FileInputStream stream=new FileInputStream("two.jpg"))
        {
            int c;
            while ((c =stream.read())!=-1)
            {
                System.out.print((char)c); // explicit type casting
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }

    }
}
