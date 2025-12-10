import java.util.ArrayDeque;
public class CollectionArrayDeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> name=new ArrayDeque<>();
        name.push(3);
        name.push(2);
        name.push(5);
        System.out.println(name);
        System.out.println(name.poll()); // remove the first header element
        System.out.println(name.peek()); // it display or fetch the first header element
        System.out.println(name);
        name.push(10);
        System.out.println(name);
        name.pop();
        System.out.println(name);
        name.addFirst(20);
        System.out.println(name);
        name.addLast(30);
        System.out.println(name); // we can add elements from both the ends
        System.out.println(name.size());
        name.add(11);
        System.out.println(name);
    }
}
