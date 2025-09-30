import java.util.*;
public class exception2 {
    public static void main(String args[]){
        //nested try-catch block
        try{
            System.out.println("outer try block");
                    try{
                        System.out.println("inner try block");
                        int arr[] = {1,2,3};
                        System.out.println(arr[3]);
                    }
                    catch(ArrayIndexOutOfBoundsException e1){
                        System.out.println("given index is out of bounds for length 3");
                    }
                    int result = 10/0;
            }
            catch(ArithmeticException e2){
                System.out.println("cannot divide by 0");
            }
       
       }
}
