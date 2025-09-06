package basics;

public class MethodOverriding {
    public static void main(String[] args){
        Bicycle bicycle = new Bicycle();
        bicycle.wheels();
    }
}

class Vehicle{
     void wheels(){  //overriden method
        System.out.println("The vehicle has wheels");
    }
}

class Bicycle extends Vehicle{

    @Override
    void wheels(){  //overriding method
        System.out.println("The Bicycle has 2 wheels");
    }
}
