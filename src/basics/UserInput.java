package basics;

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your Name?");
        String name = scanner.nextLine();

        System.out.println("How old are you?");
        int age = scanner.nextInt();

        scanner.nextLine();  //for reading previous \n of nextInt() method

        System.out.println("What is your favourite food?");
        String food = scanner.nextLine();

        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("Food:"+food);
    }
}
