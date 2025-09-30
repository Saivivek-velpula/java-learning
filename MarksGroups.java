import java.util.Scanner;
public class MarksGroups {
    public static void main(String args[]){
        Scanner input=new Scanner(System.in);
        int Marks[]=new int[10];
        int Group[]=new int [10];
        
        System.out.println("enter the marks of 10 members");
        int i;
        for(i=0;i<10;i++){
            System.out.print("Marks["+i+"] :");
            Marks[i]=input.nextInt();
            ++Group[(int)(Marks[i]/10)];
        }
        System.out.println("****************");
        System.out.println("Group\t Frequency");
        for(i=0;i<10;i++){
            System.out.println(i+"\t "+Group[i]);
        }
        }
}
