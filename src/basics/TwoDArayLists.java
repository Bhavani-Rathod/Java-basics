package basics;

import java.util.ArrayList;

public class TwoDArayLists {
    public static void main(String[] args){
        ArrayList<String> arr1 = new ArrayList<>();
        arr1.add("a");
        arr1.add("b");

        ArrayList<String> arr2 = new ArrayList<>();
        arr2.add("c");
        arr2.add("d");

        ArrayList<String> arr3 = new ArrayList<>();
        arr3.add("e");
        arr3.add("f");

        ArrayList<ArrayList<String>> mainArr = new ArrayList<>();
        mainArr.add(arr1);
        mainArr.add(arr2);
        mainArr.add(arr3);

        System.out.println(mainArr);
        System.out.println(mainArr.get(0).get(1));
    }
}
