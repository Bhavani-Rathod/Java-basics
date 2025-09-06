package basics;

public class AbstractClass {
    public static void main(String[] args){

        Coconut coconut = new Coconut("Coconut");
        coconut.grow();
        coconut.seeds();

        System.out.println(coconut.name);
    }
}

abstract class Trees{

    String name;
    //Only abstract class can have abstract methods
    abstract void seeds();

    void grow(){
        System.out.println("Tree is growing");
    }

    Trees(String name){
        this.name = name;
        System.out.println(name);
    }
}

class Coconut extends Trees{

    Coconut(String name) {
        super(name);
    }

    @Override
    void seeds() {
        System.out.println("Coconut is a seed itself");
    }
}