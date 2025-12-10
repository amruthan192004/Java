import java.util.PriorityQueue;
import java.util.Queue;

public class queueTopicPriorityqueue {
    public static void main(String[] args) {
        Queue<Integer> num = new PriorityQueue<>();
        num.offer(5);
        num.offer(2);
        num.offer(3);
        num.offer(8);
        num.offer(1);
        System.out.println(num);
        num.poll(); // delete element
        System.out.println(num);
        num.peek();// del at 1st
        System.out.println( num.hashCode());

        System.out.println(num.size());
        //num.size();
        //System.out.println(num);
        num.add(13);
        System.out.println(num);
    }
}
 // inserting Rear end , Delete at front end;FIFO
// priority quest , removing the elements sin assending or decending order, no null value except, implements,OFFER  addd ele , POLL remove element, PEEK access from front
//array Deque , two end , delete or insert at both  ends , no null value except OFFER  addd ele , POLL remove element, PEEK access from front push and pop
//