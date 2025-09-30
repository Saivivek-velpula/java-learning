import java.util.*;
public class LinkedList4 {
    public static void main(String args[]){
        //creation a linked list
        LinkedList<String> animals = new LinkedList<>();

         //adding elements
        animals.add("Cat");
         animals.add("Dog");
         animals.add("Frog");
         animals.add("Rat");
         System.out.println(animals);

         //using for each loop
         System.out.println("Accessing the Aanimals elements");
         for (String animal : animals) {
            System.out.println(animal);
         }
    }
}
