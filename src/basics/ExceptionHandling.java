package basics;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHandling {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        exceptions();
    }

    static void exceptions(){

        try {
            System.out.println("Enter the number to divide: ");
            int x = scanner.nextInt();

            System.out.println("Enter the number that divide by: ");
            int y = scanner.nextInt();

            int z = x/y;

            System.out.println("The result is: "+z);

        }
        catch(ArithmeticException e){
            System.out.println("Zero is not allowed here");
        }
        catch (InputMismatchException e){
            System.out.println("Only integer values are allowed");
        }
        catch (Exception e){
            System.out.println("Something went wrong: "+e);
        }
        finally {
            System.out.println("This will always gets executed");
            scanner.close();
        }
    }
}
