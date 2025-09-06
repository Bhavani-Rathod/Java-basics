package basics;

public class LocalGlobalVars {

    public static void main(String[] args){
        Cars car1 = new Cars(4);
        Cars car2 = new Cars(6);

        System.out.println(car2.wheels);

        //Global variable "carName"
        car1.carName = "Bugatti";
        System.out.println(car1.carName);

        car1.carName();
    }
}

class Cars{
    //Global Variable
    String carName;
    int wheels;

    Cars(int wheels){

        this.wheels = wheels;
        //Local Variables
        String colour="blue";
        double price = 60000.00;
        System.out.println(wheels);
        System.out.println(colour);
        System.out.println(price);

        System.out.println();
    }

    void carName(){
        System.out.println("The car name is: "+carName);
    }
}