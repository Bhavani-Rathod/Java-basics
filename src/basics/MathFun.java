package basics;

import java.util.Scanner;

public class MathFun {
    public static void main(String[] args) {
        float a = 3.3f;
        float b = -10.8f;
        int x = 10;

        float max = Math.max(a,x);
        System.out.println(max);

        float min = Math.min(a,b);
        System.out.println(min);

        float absolute = Math.abs(b);
        System.out.println(absolute);

        int absVal = Math.abs(x);
        System.out.println(absVal);

        double sqroot = Math.sqrt(-b);
        System.out.println(sqroot);

        double roundUp = Math.ceil(a);
        System.out.println(roundUp);
        double roundDown = Math.floor(b);
        System.out.println(roundDown);

        //hypotenuse of a triangle
         double p;
         double q;
         double r;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter P:");
        p = scanner.nextDouble();

        System.out.println("Enter Q:");
        q=scanner.nextDouble();

        r = Math.sqrt((p*p)+(q*q));
        System.out.println(r);
    }
}
