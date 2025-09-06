package basics;

public class TwoDArrays {
    public static void main(String[] args){
        String[][] str = {{"A","B","C"},
                {"D","E","F"},
                {"G","H","I"}
        };

        System.out.println(str[0][1]);

        for (int row=0; row<str.length; row++){
            System.out.println();
            for (int column=0; column<str[row].length; column++){
                System.out.print(str[row][column]+" ");
            }
        }

        System.out.println();

        //Another way of defining
        String[][] arr = new String[2][2];
        arr[0][0] = "a";
        arr[0][1] = "b";
        arr[1][0]= "c";
        arr[1][1] = "d";

        for (int row=0; row<arr.length; row++){
            System.out.println();
            for (int column=0; column<arr[row].length; column++){
                System.out.print(arr[row][column]+" ");
            }
        }

    }
}
