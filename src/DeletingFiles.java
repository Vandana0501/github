import java.io.File;

public class DeletingFiles {
    public static void main(String[] args) {
        File obj=new File("ten.txt");
        if(obj.exists())
        {
           if(obj.exists())
           {
               System.out.println("file deleted successfully");
           }
        }
        else {
            System.out.println("failed to delete file");
        }
        obj.delete();
    }
}
