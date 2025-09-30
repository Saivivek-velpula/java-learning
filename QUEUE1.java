import java.util.Comparator;
import java.util.PriorityQueue;
public class QUEUE1 {
    public static void main(String args[]){
        PriorityQueue<Integer> q = new PriorityQueue<>();
        System.out.println(q);

        //addition of elements into the queue
        q.add(101);
        q.offer(120);
        q.add(99);
        q.offer(150);
        q.offer(135);
        System.out.println(q);

        //retrieval of elements from the queue
        System.out.println("higher priority value:"+q.peek());

        //deletion of elements from the queue
        System.out.println("removing element:"+q.poll());
        System.out.println("removing element:"+q.remove());
        System.out.println(q);

        //verification of elements in the queue
        System.out.println(q.contains(150));
        System.out.println(q.contains(200));

         //size of priority queue
         System.out.println("Size :"+q.size());

        //removing all elements according to priority
        while(!q.isEmpty()){
            System.out.println(q.poll());
        }

        //higher priority to the highest integer 
        PriorityQueue <Integer> q2 = new PriorityQueue<>(Comparator.reverseOrder());

        q2.add(10);
        q2.offer(12);
        q2.add(90);
        q2.offer(160);
        q2.offer(35);
        System.out.println(q2);

        while(!q2.isEmpty()){
            System.out.println(q2.poll());
        }

       
    }   
}
