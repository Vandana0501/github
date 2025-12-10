import java.util.TreeSet;
public class SetTreeset {
    public static void main(String[] args) {
        TreeSet<Integer> n=new TreeSet<>(); // tree set maintain ascending order
        n.add(2)

        ;
        n.add(1);
        n.add(35);
        n.add(10);
        n.add(20);
        System.out.println(n);
        n.remove(10); // remove the particular number
        System.out.println(n);
        System.out.println(n.first()); // it print first smaller number
        System.out.println(n.last()); // it print last larger number
        System.out.println(n.ceiling(3)); // print greatthan or equal to that given number
        System.out.println(n.floor(10)); // it will print less than or equal to the given number
        System.out.println(n);
        System.out.println(n.higher(20)); // greaterthan
        System.out.println(n);
        System.out.println(n.lower(2)); // lessthan
        System.out.println(n);
    }
}
