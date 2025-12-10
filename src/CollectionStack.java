import java.util.Stack;
public class CollectionStack {
    public static void main(String[] args) {
        Stack<Integer>number=new Stack<>();
        number.push(3);
        number.push(5);
        number.push(6);
        System.out.println(number);
        number.pop(); // remove the element from the stack
        System.out.println(number);
        System.out.println(number.isEmpty()); // it will show array is there or not
        System.out.println(number.capacity()); // capacity is stores max number
        System.out.println(number.iterator()); // it fetch one one elements at a time
    }
}
