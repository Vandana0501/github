public class Exceptionhandle3 {
    public static void main(String[] args) {
        try{
            String name= "vandhu"; // NullPointException
            System.out.println(name);
        }
        catch (Exception e) // for 1 try block we can use multiple catch block
        {
          System.out.println(e);
        }

        finally {
            System.out.println("Mandatory");
        }
    }
}
