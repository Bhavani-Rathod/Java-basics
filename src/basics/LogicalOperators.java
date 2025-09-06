package basics;

import java.util.Scanner;

public class LogicalOperators {
    public static void main(String[] args){
        int age = 16;

        if(age<=10){
            System.out.println("Under Age");
        }
        else if(age==18 && age<=18){
            System.out.println("Adult");
        }
        else{
            System.out.println("Old");
        }

        //Or operator game example
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter q or Q to quit");
        String response = scanner.next();

        if (response.equals("q") || response.equals("Q")){
            System.out.println("Quit Game");
        }
        else {
            System.out.println("Continue to Game");
        }


        //Not operator

        System.out.println("Enter q or Q to quit");
        String input = scanner.next();

        if (!input.equals("q") && !input.equals("Q")){
            System.out.println("Continue to Game");
        }
        else {
            System.out.println("Quit Game");
        }
    }
}
