package basics;

public class Swapping {
    public static void main (String[] args){
        int x = 10;
        int y = 2;

        System.out.println("x:"+x);
        System.out.println("y:"+y);

        x=y;

        System.out.println("x:"+x);
        System.out.println("y:"+y);

        //temp var example
        int a = 3;
        int b = 6;
        int temp;

        temp = a;
        a = b;
        b = temp;

        System.out.println("a:"+a);
        System.out.println("b:"+b);
    }
}
