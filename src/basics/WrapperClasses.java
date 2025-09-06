package basics;

public class WrapperClasses {
    public static void main(String[] args){

        //called autoboxing
        Boolean b = true;
        Integer i = 123;
        Character c = 'a';
        Double d = 12.437395;
        Float f = 1.23f;
        Short s = 12;
        Byte by = 1;
        Long l = 293L;

        //String is not a wrapper class as it is already a reference data type

        //called unboxing
        if (c=='a'){
            System.out.println("true");
        }
    }
}
