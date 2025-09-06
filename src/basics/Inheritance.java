package basics;

public class Inheritance {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Birds birds = new Birds();

        animal.sleep();
        birds.walk();

//animal child class shares same common "breathes" variable of parent class, and also have its unique attribute "legs" aswell
        System.out.println(animal.breathes+","+animal.legs);
        System.out.println(birds.breathes+","+birds.wings);
        birds.fly();
    }
}

//Parent class
class Living{
    boolean breathes = true;

    void walk(){
        System.out.println("This living being can walk");
    }

    void sleep(){
        System.out.println("This living being can sleep");
    }
}

//child class
class Animal extends Living{
    int legs=4;
}

//child class
class Birds extends Living{
    int wings = 2;

    void fly(){
        System.out.println("Birds can fly");
    }
}
