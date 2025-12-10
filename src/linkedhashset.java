import java.util.LinkedHashSet;
import java.util.TreeSet;

public class linkedhashset {
    public static void main(String[] args) {
        LinkedHashSet<Integer> t = new LinkedHashSet<>();
        t.add(14);
        t.add(15);
        t.add(2);
        t.add(60);
        t.add(3);
        t.add(1);// prints as per user input
        System.out.println(t);
        t.remove(1);
        System.out.println(t);
        System.out.println( t.size());
        System.out.println( t.contains(12));
        System.out.println(t.hashCode());
        System.out.println(t.reversed());
        System.out.println(t);
        System.out.println( t.getFirst());
        System.out.println( t.getLast());
        System.out.println( t.iterator().next());

    }
}

