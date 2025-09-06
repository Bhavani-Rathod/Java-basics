package basics;

public class Arrays {
    public static void main(String[] args){
        String[] str = {"Hi", "Bye", "Hello"};
        str[1] = "Hey";
        System.out.println(str[1]);
        System.out.println();

        //different way to define array
        String[] arr = new String[3];
        arr[0]  = "Hi";
        arr[1] = "Hello";
        arr[2] = "Hey";

        System.out.println(arr[2]);
        System.out.println();

        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
