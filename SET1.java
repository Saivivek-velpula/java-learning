import java.util.HashSet;
public class SET1 {
  public static void main (String args[]){
    HashSet<Integer> hs = new HashSet<>();
    System.out.println(hs);

    //adding elements to the hashset
    hs.add(1);
    hs.add(6);
    hs.add(6);
    hs.add(50);
    hs.add(9);
    hs.add(9);
    hs.add(63);
    hs.add(99);
    hs.add(102);
    System.out.println(hs);
    System.out.println(hs.isEmpty());
    System.out.println(hs.size());

    //retrieval of elements from the hashset
    for (Integer num : hs) {
        System.out.println(num);
    }

    //verification of elements 
    System.out.println(hs.contains(105));
    System.out.println(hs.contains(63));

    //removing elements
    hs.remove(9);
    hs.remove(6);
    hs.remove(99);
    System.out.println(hs);

    //clearing all elements
    hs.clear();
    System.out.println(hs);
    System.out.println(hs.isEmpty());
    System.out.println(hs.size());
  }  
}
