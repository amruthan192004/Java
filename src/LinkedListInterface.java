import java.util.ArrayList;
import java.util.List;

public class LinkedListInterface {
    public static void main(String[] args) {
        ArrayList<String> fruites = new ArrayList<String>();
        fruites.add("apple");
        fruites.add("orange");
        fruites.add("pear");
        fruites.add("banana");
        System.out.println(fruites);
        fruites.add(1,"grapes");
        System.out.println(fruites);
        fruites.remove(1);
        System.out.println(fruites);
        System.out.println(fruites.size());
        System.out.println(fruites.get(1));
        System.out.println(fruites.set(2, "dragen fruit"));
        System.out.println(fruites);
        System.out.println(fruites.contains("apple"));
        System.out.println(fruites.isEmpty());
        fruites.remove("apple");
        System.out.println(fruites);
        fruites.addFirst("jackfruit");
        System.out.println(fruites);



    }
}
