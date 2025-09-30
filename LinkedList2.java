import java.util.*;
public class LinkedList2 {
    public static void main(String args[]){
        //creation of linked list as Queue
        Queue<String> LL =new LinkedList<>();
        System.out.println(LL);

        //adding elements
        LL.add("Cat");
        LL.add("Dog");
        LL.add("Frog");
        LL.add("Rat");
        System.out.println(LL);

         //access the first element
         String name = LL.peek();
         System.out.println(name);

         //access and removing the first element
         String name2 = LL.poll();
         System.out.println("removing name is:"+name2);
         System.out.println(LL);

         //add element at end
         LL.offer("Tiger");
         System.out.println(LL);

         //removing all elements
         LL.clear();
         System.out.println(LL);
         

    }
    
}
