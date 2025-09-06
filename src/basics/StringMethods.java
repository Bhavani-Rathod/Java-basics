package basics;

public class StringMethods {
    public static void main(String[] args){
        String name = " Bhavani";
        String em = "";

        boolean result = name.equals("bhavani");
        System.out.println(result);

        boolean res = name.equalsIgnoreCase("bhavani");
        System.out.println(res);

        int len = name.length();
        System.out.println(len);

        int ind = name.indexOf('a');  //or name.indexOf("a");
        System.out.println(ind);

         char c = name.charAt(3);
        System.out.println(c);

        String upper = name.toUpperCase();
        System.out.println(upper);

        String lower = name.toLowerCase();
        System.out.println(lower);

        boolean empty = em.isEmpty();
        System.out.println(empty);

        String trim = name.trim();
        System.out.println(trim);

        String replace = name.replace('a', 'y');
        System.out.println(replace);
    }
}
