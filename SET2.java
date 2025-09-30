import java.util.LinkedHashSet;

public class SET2 {
    public static void main(String args[]){
        //creation of a linked hash set
         LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
    System.out.println(lhs);

    //adding elements to the linked hashset
   lhs.add(1);
   lhs.add(6);
   lhs.add(6);
   lhs.add(50);
   lhs.add(9);
   lhs.add(9);
   lhs.add(63);
   lhs.add(99);
   lhs.add(102);
    System.out.println(lhs);
    System.out.println(lhs.isEmpty());
    System.out.println(lhs.size());

    //retrieval of elements from the linked hashset
    for (Integer num :lhs) {
        System.out.println(num);
    }

    //verification of elements 
    System.out.println(lhs.contains(105));
    System.out.println(lhs.contains(63));

    //removing elements
   lhs.remove(9);
   lhs.remove(6);
   lhs.remove(99);
    System.out.println(lhs);

    //clearing all elements
   lhs.clear();
    System.out.println(lhs);
    System.out.println(lhs.isEmpty());
    System.out.println(lhs.size());
    }
}
