package basics;

import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String nameLength = "";

        while (nameLength.length()<=5){
            System.out.println("Enter your name:");
            nameLength = scanner.nextLine();
        }
        System.out.println("Length exceeded");


        //Do-while loop
        String nameLen = "";

        do{
            System.out.println("Enter your name:");
            nameLen = scanner.nextLine();
        }while (nameLen.length()<=5);
        
        System.out.println("Length exceeded");

    }
}
