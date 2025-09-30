import java.util.Scanner;
public class InsertingElement {
    public static void main(String args[]){
        Scanner input=new Scanner(System.in);
        int ARRAY[]=new int[10];
        int n,i,position,Inserted_element;
        System.out.print("enter the number of elements :");
        n=input.nextInt();
        System.out.print("enter the elements:");
        for(i=0;i<=n;i++){
            ARRAY[i]=input.nextInt();
        }
        System.out.print("enter the number to be inserted :");
        Inserted_element=input.nextInt();
        System.out.print("enter the position at which the number has to be added :");
        position=input.nextInt();
        for (i=n-1;i<=position;i++){
            ARRAY[i+1]=ARRAY[i];
        }
        ARRAY[position]=Inserted_element;
        n++;
        System.out.println("the array after inserted of "+Inserted_element+" is :");
        for(i=0;i<n;i++){
            System.out.print(+ARRAY[i]+" ");
        }
    }
}
