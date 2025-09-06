package basics;

public class ForLoop {
    public static void main(String[] args){

        //Increment
        for (int i=0; i<=5; i++){
            System.out.println("Its: "+i);
        }
        System.out.println("0 to 5");

        System.out.println();

        //Another way for Increment in for loop
        for (int i=1; i<10;){
            System.out.println(i);
            i+=3;
        }

        System.out.println();

        //Decrement
        for (int i=5; i>=0; i-=2){
            System.out.println("Num: "+i);
        }
        System.out.println("ENd");
    }
}
