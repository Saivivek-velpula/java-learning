public class BufferBuilder {
    public static void main(String[] args) {
        //StringBuffer
        StringBuffer sb1 = new StringBuffer("Hello");
        
        // Append
        sb1.append(" World");
        System.out.println(sb1);
        
        // Insert
        sb1.insert(5, ",");
        System.out.println(sb1);

        sb1.delete(5, 6);
        System.out.println(sb1);

        // Reverse
        sb1.reverse();
        System.out.println(sb1); 

        //StringBuilder
        StringBuilder sb2 = new StringBuilder("Hello");
        
        // Append
        sb2.append(" World");
        System.out.println(sb2); 
        
        // Insert
        sb2.insert(5, ",");
        System.out.println(sb2); 
        
        // Delete
        sb2.delete(5, 6);
        System.out.println(sb2); 
        
        // Reverse
        sb2.reverse();
        System.out.println(sb2);
    }
}
