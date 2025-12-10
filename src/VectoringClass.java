import java.util.Vector;

public class VectoringClass {
    public static void main(String[] args) {
        Vector<Integer> phone = new Vector<>();
        phone.add(9);
        phone.add(8);
        phone.add(8);
        phone.add(6);
        phone.add(2);
        phone.add(9);
        phone.add(8);
        phone.add(6);
        phone.add(9);
        phone.add(4);
        System.out.println(phone);
        System.out.println(phone.indexOf(8));
        System.out.println(phone.lastIndexOf(8));
        System.out.println(phone.size());
        System.out.println(phone.lastIndexOf(9));
        System.out.println(phone.clone());
        System.out.println(phone.capacity());//total size of vector
        System.out.println(phone.listIterator(1));

        //peek, poll, offer,(does not support)


    }
}
