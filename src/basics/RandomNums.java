package basics;

import java.util.Random;

public class RandomNums {
    public static void main(String[] args) {
        Random random = new Random();

        int num = random.nextInt(15);
        System.out.println(num);

        double n = random.nextDouble(3);
        System.out.println(n);

        float f = random.nextFloat(8);
        System.out.println(f);

        boolean b = random.nextBoolean();
        System.out.println(b);

    }
}
