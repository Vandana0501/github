import java.io.FileReader;

public class FileReader1 {
    public static void main(String[] args) {
        try(FileReader obj=new FileReader("four.txt"))
        {
            int c;
            while ((c=obj.read())!=-1)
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
