import java.util.Scanner;
public class String4 {
    public static void main(String args[]){
        Scanner scan =new Scanner(System.in);

        //String compare
        System.out.println("enter the string 1 :");
        String str1 = scan.nextLine();
        System.out.println("enter the string 2 :");
        String str2 = scan.nextLine();
        if (str1.equals(str2)) {
              System.out.println("The strings are equal.");
        } else {
             System.out.println("The strings are not equal.");
        }

        //String reverse
        System.out.println("enter the string to reverse");
        String str =scan.nextLine();
        int i=str.length()-1;
        String reversed="";
        while(i>=0){
            reversed += str.charAt(i);
            i--;
        }
        System.out.println("reverse:"+reversed);

    }
}
