package basics;

public class MethodOverloading {
    public static void main(String[] args){
        int a = 2;
        int b = 1;

        int r = add(a,b);
        System.out.println(r);
        System.out.println(add(b,a,6));
        System.out.println(add(2.0, 7.2));
    }

    static int add(int x, int y){
        return x+y;
    }

    static int add(int x, int y, int z){
        int result = x+y-z;
        return result;
    }

    static double add(double x, double y){
        return x-y;
    }
}
