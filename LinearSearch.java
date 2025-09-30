import java.util.Scanner;
public class LinearSearch {
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        int arr[]=new int[100];
        int i,n,search,count=0;
        
        System.out.println("enter the number of elements : ");
        n=scan.nextInt();
        System.out.println("enter the elements :");
        for (i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
  
         System.out.println("enter the search element : ");
         search=scan.nextInt();
         for(i=0;i<n;i++){
            if(arr[i]==search){
                count++;
                
            }
            
         }
        if(count==1){
            System.out.println("search element is found "+search);
        }
        else{
             System.out.println("search element is not found in the given array");
        }
    }
}
