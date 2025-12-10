import java.util.Stack;

public class stack1 {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>(); // Stack<dt> class name = ne class name<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        System.out.println(stack.pop());
        System.out.println(stack.push(5));
        System.out.println(stack.isEmpty());
    }
}
