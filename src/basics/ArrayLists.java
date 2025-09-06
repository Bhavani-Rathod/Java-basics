package basics;

import java.util.ArrayList;

public class ArrayLists {
    public static void main(String[] args) {
        ArrayList<String> food = new ArrayList<>();

        food.add("Paneer");
        food.add("Roti");
        food.add("Rice");

        food.set(1,"Dal");
        food.remove("Rice");

        System.out.println(food.contains("Book"));
        System.out.println(food.indexOf("Rice"));
        System.out.println(food.size());

        System.out.println();

        for (int i=0; i<food.size(); i++){
            System.out.println(food.get(i));
        }

        System.out.println();

        System.out.println(food.get(1));
        food.clear();
        System.out.println(food.size());
    }
}
