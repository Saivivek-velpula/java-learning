import java.util.Scanner;
public class exception1 {
    public static void main(String args[]){
        System.out.println("programs starts");

        int b,h;
        boolean flag;
        Scanner scan = new Scanner(System.in);
        b = scan.nextInt();
        h = scan.nextInt();

        try{
            if(b>0 && h>0){
                flag = true;
            }
            else{
                throw new Exception("hi hello");
            }
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println("program ends");
    }
}
