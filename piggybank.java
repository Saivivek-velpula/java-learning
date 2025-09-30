import java.util.Scanner;
public class piggybank {
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);
        System.out.print("enter number of 10 rupee coins: ");
        int num_of_10_coins = s.nextInt();
        System.out.print("enter number of 5 rupee coins : ");
        int num_of_5_coins = s.nextInt();
        System.out.print("enter number of 2 rupee coins:  ");
        int num_of_2_coins = s.nextInt();
        System.out.print("enter  number of 1 rupee coins: ");
        int num_of_1_coins = s.nextInt();
        System.out.print("---------------------------------\n");
        int total = (num_of_10_coins*10)+(num_of_5_coins*5)+(num_of_2_coins*2)+(num_of_1_coins*1);
        System.out.println("total amount that stored in piggy bank:  "+total);
        System.out.print("---------------------------------");
    }
}
