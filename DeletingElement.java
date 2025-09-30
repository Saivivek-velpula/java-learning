import java.util.Scanner;
public class DeletingElement {
    public static void main(String args[]){
        Scanner input=new Scanner(System.in);
        int ARRAY[]=new int[10];
        int n,i,position;
        System.out.print("enter the number of elements :");
        n=input.nextInt();
        System.out.print("enter the elements:");
        for(i=0;i<=n;i++){
            ARRAY[i]=input.nextInt();
        }
        System.out.print("enter the position at which the number has to be delete :");
        position=input.nextInt();
        for (i=position-1;i<=n;i++){
            ARRAY[i]=ARRAY[i+1];
        }
        n--;
        System.out.println("the array after deletion is :");
        for(i=0;i<=n;i++){
            System.out.print(+ARRAY[i]+" ");
        }
    }
}
