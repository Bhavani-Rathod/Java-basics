package pass_by_value;

public class PassByValueEg2 {
    public static void main(String[] args) {
        String name = "John";
        System.out.println(name);

        changeName(name);
        System.out.println(name);  //still points to name string bcs String cannot e modified

        //Integer Wrapper class example
        Integer x = 10;
        System.out.println(x);

        changeValue(x);
        System.out.println(x);
    }

    static void changeName(String naam){  //copy of name reference (address) value passed here
        naam = "Mary";  /*assigning a new value here, and naam points to new object "Mary" here bcs Strings
                        are immutables and cannot be modified, that's why attempt to modify here will create a
                         new string */
    }

    static void changeValue (Integer n){
        n=20;  //n points to different object bcs wrapper class like integer are immutable
    }
}
