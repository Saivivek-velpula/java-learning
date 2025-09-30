import java.util.LinkedList;

public class QUEUE3 {
    public static void main(String args[]){
        LinkedList<Integer> q = new LinkedList<>();
        System.out.println(q);

        //addition of elements into the queue
        q.add(101);
        q.offer(120);
        q.addFirst(99);
        q.offerFirst(150);
        q.offer(220);
        q.offer(420);
        q.addLast(200);
        q.offerLast(135);
        System.out.println(q);

         //size of priority queue
         System.out.println("Size :"+q.size());

        //retrieval of elements from the queue
        System.out.println("higher priority value:"+q.peek());
        System.out.println(q.peekFirst());
        System.out.println(q.peekLast());

        //deletion of elements from the queue
        System.out.println("removing element:"+q.poll());
        System.out.println("removing element:"+q.pollFirst());
        System.out.println("removing element:"+q.pollLast());
        System.out.println("removing element:"+q.remove());
        System.out.println("removing element:"+q.removeFirst());
        System.out.println("removing element:"+q.removeLast());
        System.out.println(q);

        //verification of elements in the queue
        System.out.println(q.contains(150));
        System.out.println(q.contains(220));

    }   
}

