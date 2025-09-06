package basics;

public class ObjectPassing {
    public static void main(String[] args) {
        Car car1 = new Car("Tesla");
        Car car2 = new Car("BMW");

        Garage garage = new Garage();

        garage.park(car1);

        System.out.println();
        garage.park(car2);

    }
}

class Car{
    String name;
    Car(String name){
        this.name = name;
    }
}

class Garage{

    void park(Car car){

   //We can access name variable of class Car here, bcs we have passed car object as parameter in park method
        System.out.println("Your car "+car.name+" is parked in garage");
    }

}