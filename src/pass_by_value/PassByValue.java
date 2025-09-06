package pass_by_value;

public class PassByValue {
    public static void main(String[] args){
        int x = 10;
        changeVal(x);
        System.out.println(x);  //x is till pointing to 10
    }

    static void changeVal(int n){   //value of x will be copied here
        n=20; //n is assigned with new value, and now n is pointing to new object i.e. 20
    }
}
