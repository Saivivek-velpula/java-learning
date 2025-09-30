import java.util.Scanner;
public class Matrix {
        public static int r1,c1,r2,c2,i,j,k;
        public static int a[][]=new int[10][10];
        public static int b[][]=new int [10][10];
        public static int c[][]=new int [10][10];
        public static Scanner scan = new Scanner (System.in);
        
    public static void main(String args[]){
       
        int choice;
        do{
            System.out.println("******* MAIN MENU *******");
            System.out.println("1.Read the two matrix");
            System.out.println("2.Add two matrix");
            System.out.println("3.Multiplay two matrix");
            System.out.println("4.Transpose the matrix");
            System.out.println("5.Exit");
            System.out.print("enter your choice :");
            choice = scan.nextInt();
            switch(choice){
                case 1: read_matrix();
                        break;
                case 2: add_matrix();
                        break;
                case 3: multi_matrix();
                        break;
                case 4: transpose_matrix();
                        break;
                case 5: System.out.println("exiting-------");
                        break;
                default : System.out.println("invalid choice");
            }
        }while(choice!=5);
        
    }
    public static void read_matrix(){
        System.out.print("enter the rows and columns of matrix 1 :");
        r1=scan.nextInt();
        c1=scan.nextInt();
        System.out.println("enter the elements in matirx 1 :");
        for(i=0;i<r1;i++){
            for(j=0;j<c1;j++){
                a[i][j]=scan.nextInt();
            }
          }
        System.out.print("enter the rows and columns of matrix 2 :");
        r2=scan.nextInt();
        c2=scan.nextInt();
        System.out.println("enter the elements in matirx 2 :");
        for(i=0;i<r1;i++){
            for(j=0;j<c1;j++){
                b[i][j]=scan.nextInt();
            }
          }
     }
     public static void add_matrix(){
        if(r1==r2 && c1==c2){
            System.out.println("addition is possible\n");
            for(i=0;i<r1;i++){
                for(j=0;j<c1;j++){
                        c[i][j]= a[i][j]+b[i][j];
                }
            }
            display(r1,c1);
        }
        else{
            System.out.println("addition is not possible");
        }
     }
     public static void display(int rows, int cols) {
        display(rows, cols, c);
    }
     public static void display(int ro,int co,int[][] matrix){
        for(i=0;i<ro;i++){
            for(j=0;j<co;j++){
                    System.out.print(matrix[i][j]+"  ");
            }
            System.out.println();
        }
        System.out.println();
     }
     public static void multi_matrix(){
        if(c1==r2){
            System.out.println("multiplication is possible\n");
            for(i=0;i<r1;i++){
                for(j=0;j<c2;j++){
                    c[i][j]= 0;
                        for(k=0;k<c1;k++){
                            c[i][j]+= a[i][k]*b[k][j];
                        }
                }
            }
            display(r1,c2,c);
        }
        else{
            System.out.println("multiplication is not possible");
        }
     }
     public static void transpose_matrix(){
        
            System.out.println("transpose matrix A is possible\n");
            int[][] transposeA = new int[c1][r1];
            for(i=0;i<r1;i++){
                for(j=0;j<c1;j++){
                        transposeA[i][j]= a[j][i];
                }
            }
            display(r1,c1,transposeA);
            System.out.println("transpose matrix B is possible\n");
            int[][] transposeB = new int[c1][r1];
            for(i=0;i<r2;i++){
                for(j=0;j<c2;j++){
                        transposeB[i][j]= b[j][i];
                }
            }
            display(r2,c2,transposeB);
    }
}
