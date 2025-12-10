import java.util.*;
public class LinkedList1 {
    public  static void main(String[] args) {
        LinkedList<String> car = new LinkedList<>();
        car.add("Benz");
        car.add("maruthi");
        car.add("daniel");
        car.add("karl");
        car.add("honda");
        System.out.println(car);
        System.out.println(car.size());
        System.out.println(car.contains("maruthi"));
        car.remove("maruthi");
        System.out.println(car);
        System.out.println(car.peek());// to access the 1st  or  head element
        System.out.println(car.poll());// remove 1st element
        System.out.println(car);
        System.out.println(car.indexOf("daniel"));
        System.out.println(car);
        System.out.println(car.offer("TVs"));
        System.out.println(car.clone());
    }
}

