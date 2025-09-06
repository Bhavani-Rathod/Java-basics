package basics;

public class StaticKeyword {
    public static void main(String[] args) {
        Human human1 = new Human("Jack");
        Human human2 = new Human("Rose");

        human1.human();
        human2.human();
        System.out.println(Human.hands); /*No need of using object name to access static variable "hands".
        Can use class name "Human" itself to access static member*/

        Human.legs();
    }
}

class Human{
    String name;
    int humans;
    static int hands;
    static int legs = 2; //static variable

    Human(String name){
        this.name = name;
        humans++;
        hands++; //Shared variable, bcs it is static. ANd that's why it'll keep track of old increament of first instance
    }

    void human(){
        System.out.println("Total humans: "+humans);
    }

    //static method
    static void legs(){
        System.out.println("Total legs: "+legs);  //can only use static variable (eg: legs) inside a static method
    }
}
