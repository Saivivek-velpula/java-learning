import java.util.Scanner;
public class MarksMemo {
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        int Marks[][]=new int[10][3];
        int i,j,total=0;
        float Avg[]=new float[10];
        float avg=0;
        for(i=0;i<10;i++){
            System.out.println("enter the marks of student number "+i+" in 3 subjects :");
            for (j=0;j<3;j++){
                Marks[i][j]=scan.nextInt();
            }
        }
        System.out.println("STUD NO\t MARKS IN 3 SUBJECTS\t TOTAL MARKS\t AVERAGE");
        for(i=0;i<10;i++){
            System.out.print(i+"\t");
            for(j=0;j<3;j++){
                System.out.print(Marks[i][j]+"   ");
                total+=Marks[i][j];
            }
            System.out.print("\t\t "+total);
            Avg[i]=(float)total/3;
            System.out.printf("\t\t %.2f%n\n", Avg[i]);
            total=0;
        }
        System.out.print("the class average : ");
        for(i=0;i<10;i++){
                avg+=Avg[i];
        }
        avg=avg/10;
        System.out.printf("%.2f%n\n",avg);
    }
}
