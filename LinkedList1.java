import java.util.*;
public class LinkedList1 {
    public static void main(String args[]){
        //creation of a linked list
        LinkedList<String> LL = new LinkedList<>();
        System.out.println(LL);

        //adding method 
        LL.add("Cat");
        LL.add("Dog");
        LL.add("Frog");
        LL.add("Rat");
        System.out.println(LL);

        //adding All method
        Vector<String> v= new Vector<>(); 
        v.add("Java");
        v.add("Python");
        v.add("C++");
        
        LL.addAll(v);
        System.out.println(LL);

        //adding at index value
        LL.add(2,"Lion");
        System.out.println(LL);

        //access to linked list
        String name=LL.get(3);
        System.out.println(name);

        //change elements in linked list
        LL.set(5,"Elephant");
        System.out.println(LL);

        //for verification
        System.out.println(LL.contains("Java"));
        System.out.println(LL.contains("Python"));

        //finding index
        System.out.println(LL.indexOf("Lion"));
        

        //removing elements
       LL.remove(5);
       System.out.println(LL);

        LL.remove("Lion");
        System.out.println(LL);

        LL.removeAll(LL);
        System.out.println(LL);
    }
}
