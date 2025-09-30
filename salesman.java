import java.util.Scanner;
public class salesman {
    public static void main(String args[]){
        Scanner scan= new Scanner(System.in);
        int arr[][]=new int[3][3];
        int i,j,totalsales=0;
        for (i=0;i<3;i++){
            System.out.println("enter the sales of 3 items sold by salemans "+i+" :");
            for(j=0;j<3;j++){
                arr[i][j]=scan.nextInt();
            }
        }
        for (i=0;i<3;i++){
            System.out.print("Total sales by a salesman "+i+" :");
            for (j=0;j<3;j++){
                totalsales+=arr[i][j];
            }
            System.out.println(+totalsales);
            totalsales=0;
        }
        for (i=0;i<3;i++){
            System.out.print("Total sales by a item "+i+" :");
            for (j=0;j<3;j++){
                totalsales+=arr[j][i];
            }
            System.out.println(+totalsales);
            totalsales=0;
        }
    }
}
