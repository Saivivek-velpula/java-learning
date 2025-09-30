import java.util.*;
public class ArrayList1{
    public static void main(String args[]){
        ArrayList<String> arrList = new ArrayList<>();
        
        //add method in arrayList 
        arrList.add("Apple");
        arrList.add("Banana");
        arrList.add("Orange");
        System.out.println(arrList);

        //add method using index value
        arrList.add(0,"Pineapple");
        arrList.add(2,"Watermelon");
        System.out.println(arrList);

        //searching element 
        System.out.println(arrList.contains("Watermelon"));
        
        //using contains ALL() method
        ArrayList<String> arrList2 = new ArrayList<>();

        arrList2.add("Banana");
        arrList2.add("Pineapple");
        
        System.out.println(arrList.containsAll(arrList2));

        //updating elements using index value
        arrList.set(2,"Mango");
        System.out.println(arrList);

       //finding index value and frist and last element
       System.out.println(arrList.indexOf("Apple"));

       Collections.sort(arrList);
       System.out.println(arrList.get(0));
       System.out.println(arrList.get(arrList.size()-1));

       // size of ArrayList
    
       System.out.println("size ="+arrList.size());

       //for-each
       for (String string : arrList) {
        System.out.println(string);
       }
    }
}
