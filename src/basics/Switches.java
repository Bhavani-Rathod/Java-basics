package basics;

public class Switches {
    public static void main(String[] args) {
        String color = "Black";

        switch (color){
            case "Yellow": System.out.println("Yellow");
            break;
            case "Blue": System.out.println("Blue");
            break;
            case "Black": System.out.println("Black");
            break;
            case "Pink": System.out.println("Pink");
            break;
            default: System.out.println("Other color");
        }

    }
}
