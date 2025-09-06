package basics;

public class PrintfMethod {
    public static void main(String[] args) {
        System.out.printf("Hi, I have %d rupees", 100);

        int i = 10;
        char ch = '#';
        double db = 2.34;
        String str = "abc";
        boolean b = true;
        float fl = 2.3f;
        long l = 12L;
        short sh = 2;
        byte by = 2;
        float f = 1233;

        System.out.println();
        System.out.printf("I will come at %d pm", i);

        System.out.println();
        System.out.printf("%c", ch);

        System.out.println();
        System.out.printf("%f",fl);

        System.out.println();
        System.out.printf("%d",l);

        System.out.println();
        System.out.printf("%d", sh);

        System.out.println();
        System.out.printf("%d",by);

        System.out.println();
        System.out.printf("Its %b", b);

        System.out.println();
        System.out.printf("%s",str);

        System.out.println();
        System.out.printf("%f",db);

        System.out.println();
        System.out.printf("%.2f",db);

        System.out.println();
        System.out.printf("0%f",db);

        System.out.println();
        System.out.printf("%10s",str);

        System.out.println();
        System.out.printf("%20f",db);

        System.out.println();
        System.out.printf("%,f",f);
    }
}
