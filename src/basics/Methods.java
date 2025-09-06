package basics;

public class Methods {
    public static void main(String[] args) {
        hello();
        int a=2;
        int b=4;
        int z = add(a,b);  //arguments
        System.out.println(z);
        System.out.println(add(1,2));
    }

    static void hello(){
        System.out.println("hello");
    }
                    //parameters
    static int add(int x, int y){
        int z = x+y;
        return z;
    }
}
