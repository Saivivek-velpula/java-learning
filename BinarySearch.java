import java.util.Scanner;
public class BinarySearch {
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        int arr[]=new int[100];
        int i,n,search,count=0,low,high,mid;
        
        System.out.println("enter the number of elements : ");
        n=scan.nextInt();
        System.out.println("enter the elements :");
        for (i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
         System.out.println("enter the search element : ");
         search=scan.nextInt();
         low=0;
         high=n-1;
         while(low<=high){
            mid=(low+high)/2;
            if(arr[mid]==search){
                    System.out.println("search element is found at position "+i+" element is "+search);
                    count++;
                    break;
            }
            else if(search<mid){
                high=mid+1;
            }
            else{
                low=mid+1;
            }
         }
        if(count==0){
            System.out.println("search element is not found in the given array");
        }
    }
}
