package basics;

import java.util.ArrayList;

public class ForEachLoop {
    public static void main(String[] args) {
        int[] nums = {2,4,6,8,10};

        for (int i:nums){
            System.out.println(i);
        }

        System.out.println();

        //Another example
        ArrayList<String> str = new ArrayList<>();
        str.add("A");
        str.add("B");

        for (String s:str){
            System.out.println(s);
        }
    }
}
