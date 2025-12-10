import java.util.HashSet;
import java.util.Set;

public class SetInterface1 {
    public static void main(String[] args) {
        Set<Integer> n=new HashSet<>(); // hashset random order
        n.add(2);
        n.add(1);
        n.add(35);
        n.add(10);
        n.add(20);
        System.out.println(n);
        System.out.println(n.hashCode());  // adding all the elements
        n.remove(10); // remove the particular number
        System.out.println(n);
        System.out.println(n.contains(20));
        n.clear();
        System.out.println(n);
        System.out.println(n.isEmpty());

    }
}
