import java.util.Scanner;
public class Add {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        System.out.println("enter the 3 nummbers :");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        System.out.println("sum of 3 numbers :"+(a+b+c));
    }

}
