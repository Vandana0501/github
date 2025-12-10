import java.util.PriorityQueue;

public class CollectionPriqueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> name=new PriorityQueue<>();
        name.offer(3);
        name.offer(2);
        name.offer(5);
        System.out.println(name);
        System.out.println(name.poll()); // remove the first header element
        System.out.println(name.peek()); // it display or fetch the first header element
        System.out.println(name);
    }
}
