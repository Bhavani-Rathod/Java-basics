package basics;

public class SuperKeyword {
    public static void main(String[] args) {
        Eagle eagle =  new Eagle("Kin", 2,2);
        System.out.println(eagle.legs);
        System.out.println();
        eagle.fly();
    }
}

class Bird{
    int wings;
    String name;
    String color = "black";

    Bird(String name, int wings){
        this.name = name;
        this.wings = wings;
    }

    void fly(){
        System.out.println("Birds can fly");
    }

}

class Eagle extends Bird{
    int legs;

    Eagle(String name,int legs, int wings ){

        //can access constructor of parent class directly using super keyword
        super(name, wings); /*using super keyword we're accessing constructor of the parent class,
                                and I'm accessing the parameters of its construcor here */
        this.legs = legs;

        //can access method of parent class directly using super keyword
        super.fly();

        //can access variable of parent class directly using super keyword
        System.out.println(super.color);


    }

    void fly(){
        super.fly();
        System.out.println("Eagle can fly");
    }


}