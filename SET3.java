import java.util.TreeSet;

public class SET3 {
    public static void main(String args[]){
         TreeSet<Integer> ts = new TreeSet<>();
    System.out.println(ts);

    //adding elements to the treeset
    ts.add(1);
    ts.add(6);
    ts.add(6);
    ts.add(50);
    ts.add(9);
    ts.add(9);
    ts.add(63);
    ts.add(99);
    ts.add(102);
    System.out.println(ts);
    System.out.println(ts.isEmpty());
    System.out.println(ts.size());

    //descending order
    System.out.println(ts.descendingSet());

    System.out.println("first element="+ts.first());
    System.out.println("last element="+ts.last());

    //retrieval of elements from the hastset
    for (Integer num : ts) {
        System.out.println(num);
    }

    //sub set of treeset
    System.out.println(ts.subSet(4, 51));
   

    //verification of elements 
    System.out.println(ts.contains(105));
    System.out.println(ts.contains(63));

    //removing elements
    ts.remove(9);
    System.out.println(ts.subSet( 4,51 ).remove(50));
    ts.pollFirst();
    ts.pollLast();
    System.out.println(ts);

    //clearing all elements
    ts.clear();
    System.out.println(ts);
    System.out.println(ts.isEmpty());
    System.out.println(ts.size());
    }
}
