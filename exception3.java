import java.util.Scanner;
public class exception3 {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the number");
        int a = scan.nextInt();
        try{
            Number(a);
           
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        finally{
            scan.close();
        }
    }
    public static void Number(int n){
        if(n%2==0){
            throw new IllegalArgumentException("given number is even");
        }
        else{
            System.out.println("given number is odd");
        }
        
    }
}
