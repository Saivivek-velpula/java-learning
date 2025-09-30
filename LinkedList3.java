import java.util.*;
public class LinkedList3 {
    public static void main(String args[]){
        //creation of linked list as Deque
        Deque<String> LL = new LinkedList<>();
        System.out.println(LL);

        //adding elements
        LL.add("Cat");
        LL.add("Dog");
        LL.add("Frog");
        LL.add("Rat");
        System.out.println(LL);

        //adding element at beginning and end
        LL.addFirst("Horse");
        LL.addLast("Lion");
        System.out.println(LL);

        //access the first and last elements
        System.out.println(LL.getFirst());
        System.out.println(LL.getLast());

        //removing first and last elements
        LL.removeFirst();
        System.out.println(LL);
        LL.removeLast();
        System.out.println(LL);

        LL.clear();
        System.out.println(LL);
        
    }
}
