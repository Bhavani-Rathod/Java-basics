package basics;

import java.util.Scanner;

public class NestedLoops {
    public static void main(String[] args) {
        int row;
        int column;
        String symbol = "";

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        row = scanner.nextInt();
        System.out.println("Enter the number of columns:");
        column = scanner.nextInt();
        System.out.println("Enter the symbol:");
        symbol = scanner.next();

        //To print symbol as rows and columns
        for (int i=1; i<=row; i++){
            System.out.println();
            for (int j=1; j<=column;j++ ){
                System.out.print(symbol);
            }
        }
    }
}
