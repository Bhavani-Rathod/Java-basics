package pass_by_value;

public class PassByValueEg {
    public static void main(String[] args) {
        Car car = new Car("Red");
        System.out.println(car.color);
        System.out.println("caller id of car: " + System.identityHashCode(car));  //This prints the address of variabe (reference)

        changeColor(car);
        System.out.println(car.color);

        changeCol(car);
        System.out.println(car.color);
    }

    static void changeColor(Car c){  //For objetc the reference value (ref val = Address) is copied and passed here
        c.color="Green";  //the car color gets updated here bcs c points to the same Car object
        System.out.println("caller id of c: " + System.identityHashCode(c));
    }

    static void changeCol(Car car1){
        car1 = new Car("Yellow"); //this local copy is now pointing at the new object
        System.out.println("caller id of car1: " + System.identityHashCode(car1));
    }
}

class Car{
    String color;

    Car(String c){
        color=c;
    }
}
