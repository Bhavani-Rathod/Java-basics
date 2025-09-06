package dynamic_polimorphism;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Human human;

        System.out.println("Are you a man or woman?");
        System.out.println("1=Man, 2=Woman");
        int choice = scanner.nextInt();

        if (choice==1){
            human = new Man();
            human.hair();
        }
        else if (choice==2){
            human=new Woman();
            human.hair();
        }
        else {
            System.out.println("Input is invalid");
            human = new Human();
            human.hair();
        }
    }
}
