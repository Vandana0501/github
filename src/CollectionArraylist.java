import java.util.ArrayList;
import java.util.List;

public class CollectionArraylist
{
    public static void main(String[] args)
    {
        List<String> fruits=new ArrayList<>();
        fruits.add("apple");
        fruits.add("orange");
        fruits.add("mango");
        System.out.println(fruits);
        fruits.add(1,"grapes");
        System.out.println(fruits);
        fruits.remove(3);
        System.out.println(fruits);
        System.out.println(fruits.size());
        System.out.println(fruits.get(1));
        System.out.println(fruits.set(2,"kivi"));
        System.out.println(fruits);
        System.out.println(fruits.contains("banana"));
        System.out.println(fruits.isEmpty());
        fruits.remove("grapes");
        System.out.println(fruits);
        fruits.addFirst("pineapple");
        System.out.println(fruits);
        fruits.addLast("chikko");
        System.out.println(fruits);
        fruits.clear();

    }
}
