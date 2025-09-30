import java.util.*;
public class MAPS1 {
    public static void main(String args[]){
        Map<Integer,String> map = new Hashtable<Integer,String>();
        System.out.println(map);

        //addition of elements into the map
        map.put(1,"RED");
        map.put(2,"BLUE");
        map.put(3,"GREEN");
        map.put(4,"PINK");
        map.put(5,"BLACK");
        System.out.println(map);

        //retrieval of keys from the map
        Set<Integer> keys = map.keySet();
        for (Integer k : keys) {
            System.out.println(k);
        }

        //retrieval of values from the map
        Collection<String> values = map.values();
        for (String  v: values) {
            System.out.println(v);
        }

        //retrieval of value from the map based on key
        System.out.println(map.get(1));
        System.out.println(map.get(3));

        //deletion of elements from the map
        map.remove(3);
        System.out.println(map);
        map.remove(5,"BLACK");
        System.out.println(map);

        //verification of key in tha map
       System.out.println (map.containsKey(3));
       System.out.println(map.containsKey(4));

       //verification of value in the map
       System.out.println(map.containsValue("PINK"));
       System.out.println(map.containsValue("ORANGE"));

       //updation of elements in the map
       map.put(4,"ORANGE");
       System.out.println(map);
       map.putIfAbsent(5,"BLACK");
       map.putIfAbsent(1, "YELLOW");//it will not update because key is already used
       System.out.println(map);

       map.replace(1,"YELLOW");
       System.out.println(map);

       System.out.println("set is :"+map.entrySet());
    }
}
