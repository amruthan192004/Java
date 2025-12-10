import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class setTopic {
    public static void main(String[] args) {
        Set<Integer> h = new HashSet<>();
        h.add(14);
        h.add(60);
        h.add(3);
        h.add(1);// prints in random order
        System.out.println(h);
        h.remove(1);
        System.out.println(h);
        System.out.println( h.size());
       //h.contains(12);
        System.out.println( h.contains(12));
        System.out.println(h.hashCode());


    }
}
//set is collection of unique elements ,no repeatation , no index , no order ,{}
//types of set 1.hash set ,2.treeset 3.linkedhash set
