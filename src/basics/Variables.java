package basics;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Variables {
    public static void main(String[] args){
        System.out.print("Hi\n");
        System.out.println("\tHello");
        System.out.println("\"Uff");
        System.out.println("\\BHavani");
        System.out.println("\"J\"");

        // SIngle line comment
        /* Multi
        line
        Comment
         */

        int k;  //declaration
        k = 10; //assignment
        int i = 10; //intialization

        int x = -123;
        long l = 12349374L;
        short s = 1234;
        byte b = -12;

        float f = 3.14f;
        double d = 2.272739;

        char c = '@';
        String str = "Bhavani";
        boolean z = true; //or false

        System.out.println(x);
        System.out.println("Hello:"+str);
        System.out.println(z);
    }
}