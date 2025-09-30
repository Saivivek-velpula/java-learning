import java.util.*;
public class Vectors {
    public static void main(String args[])
    {
        Vector cars = new Vector();

        //using add() method
        cars.add("Audi");
        cars.add("BMW");
        cars.add("Ferrari");
        cars.add("Porsche");

        System.out.println(cars);

        //using contains()
        System.out.println(cars.contains("Porsche"));

        //using containsAll()
        Vector cars2 = new Vector();

        cars2.add("BMW");
        cars2.add("Audi");
        System.out.println(cars.containsAll(cars2));

        //for updating value using set()
        cars.set(2,"Maruti Suzuki");
        System.out.println(cars);

        //finding index value
        System.out.println(cars.indexOf("BMW"));
        System.out.println(cars.firstElement());
        System.out.println(cars.lastElement());

        //Vectors to Arrays
        Object[] arr = cars.toArray();
        System.out.println(Arrays.toString(arr));
        
        //capacity and size of vector
        System.out.println("capacity = "+cars.capacity());
        System.out.println("size ="+cars.size());
    }
}
