import java.util.*;

public class TreeSetTopic {
    public static void main(String[] args) {
        TreeSet<Integer> t = new TreeSet<>();
        t.add(14);
        t.add(15);
        t.add(2);
        t.add(60);
        t.add(3);
        t.add(1);// prints in assending order
        System.out.println(t);
        t.remove(1);
        System.out.println(t);
        System.out.println( t.size());
        System.out.println( t.contains(12));
        System.out.println(t.hashCode());
        System.out.println(t.first());//small num
        System.out.println(t.last());//large num'
        System.out.println(t);
        System.out.println(t.higher(14));// one num high then the num
        System.out.println(t.ceiling(4));// one num greater than or equal to// num
        System.out.println(t.lower(3));// number before
        System.out.println(t.floor(4));//lesser than or equal
        t.pollFirst();
        System.out.println(t);
        t.pollLast();
        System.out.println(t);
        System.out.println(t.reversed());

        System.out.println(t);

    }
}


