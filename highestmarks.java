import java.util.Scanner;
public class highestmarks {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int arr[][]=new int[4][3];
        int i,j,highest;
        for(i=0;i<4;i++)
        {
            System.out.println("enter the marks obtained by students "+i+" :");
            for(j=0;j<3;j++){
                System.out.print("marks["+i+"]["+j+"] =");
                arr[i][j]=scan.nextInt();
            }
        }
        for(j=0;j<3;j++){
            highest=arr[0][j];
            for(i=0;i<4;i++){
                if(highest<arr[i][j]){
                    highest=arr[i][j];
                }
            }
            System.out.println("the highest marks obtained int the subjects "+j+" :"+highest);
        }
    }
}
