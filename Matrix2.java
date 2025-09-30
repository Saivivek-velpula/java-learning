import java.util.Scanner;

public class Matrix2 {
    public static int r1, c1, r2, c2, i, j, k;
    public static int a[][] = new int[10][10];
    public static int b[][] = new int[10][10];
    public static int c[][] = new int[10][10];
    public static Scanner scan = new Scanner(System.in);

    public static void main(String args[]) {
        int choice;
        do {
            System.out.println("******* MAIN MENU *******");
            System.out.println("1. Read the two matrices");
            System.out.println("2. Add two matrices");
            System.out.println("3. Multiply two matrices");
            System.out.println("4. Transpose the matrices");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scan.nextInt();
            switch (choice) {
                case 1:
                    read_matrix();
                    break;
                case 2:
                    add_matrix();
                    break;
                case 3:
                    multi_matrix();
                    break;
                case 4:
                    transpose_matrix();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 5);
    }

    public static void read_matrix() {
        System.out.print("Enter the rows and columns of matrix 1: ");
        r1 = scan.nextInt();
        c1 = scan.nextInt();
        System.out.println("Enter the elements in matrix 1:");
        for (i = 0; i < r1; i++) {
            for (j = 0; j < c1; j++) {
                a[i][j] = scan.nextInt();
            }
        }
        System.out.print("Enter the rows and columns of matrix 2: ");
        r2 = scan.nextInt();
        c2 = scan.nextInt();
        System.out.println("Enter the elements in matrix 2:");
        for (i = 0; i < r2; i++) {
            for (j = 0; j < c2; j++) {
                b[i][j] = scan.nextInt();
            }
        }
    }

    public static void add_matrix() {
        if (r1 == r2 && c1 == c2) {
            System.out.println("Addition is possible");
            for (i = 0; i < r1; i++) {
                for (j = 0; j < c1; j++) {
                    c[i][j] = a[i][j] + b[i][j];
                }
            }
            display(r1, c1, c);
        } else {
            System.out.println("Addition is not possible");
        }
    }

    public static void multi_matrix() {
        if (c1 == r2) {
            System.out.println("Multiplication is possible");
            for (i = 0; i < r1; i++) {
                for (j = 0; j < c2; j++) {
                    c[i][j] = 0;
                    for (k = 0; k < c1; k++) {
                        c[i][j] += a[i][k] * b[k][j];
                    }
                }
            }
            display(r1, c2, c);
        } else {
            System.out.println("Multiplication is not possible");
        }
    }

    public static void transpose_matrix() {
        // Transpose of matrix A
        System.out.println("Transpose of matrix A:");
        int[][] transposeA = new int[c1][r1];
        for (i = 0; i < r1; i++) {
            for (j = 0; j < c1; j++) {
                transposeA[j][i] = a[i][j];
            }
        }
        display(c1, r1, transposeA);

        // Transpose of matrix B
        System.out.println("Transpose of matrix B:");
        int[][] transposeB = new int[c2][r2];
        for (i = 0; i < r2; i++) {
            for (j = 0; j < c2; j++) {
                transposeB[j][i] = b[i][j];
            }
        }
        display(c2, r2, transposeB);
    }
    
    public static void display(int rows, int cols, int[][] matrix) {
        for (i = 0; i < rows; i++) {
            for (j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + "  ");
            }
            System.out.println();
        }
        System.out.println();
    }
}