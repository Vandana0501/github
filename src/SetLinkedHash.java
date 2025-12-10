import java.util.LinkedHashSet;
public class SetLinkedHash {
    public static void main(String[] args) {
        LinkedHashSet<Integer> n=new LinkedHashSet<>(); // Linkedhash set maintain same order
        n.add(2);
        n.add(1);
        n.add(35);
        n.add(10);
        n.add(20);
        System.out.println(n);
        n.remove(2); // remove the particular number
        System.out.println(n);
        n.addFirst(11);
        System.out.println(n);
    }
}
