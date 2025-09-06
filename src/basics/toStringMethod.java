package basics;

public class toStringMethod {
    public static void main(String[] args) {
        Sample sample = new Sample();
        System.out.println(sample); //Just using the object name calls the function toString here
    }
}

class Sample{

    String animal = "Dog";
    String bird = "Sparrow";

    public String toString(){
        return animal+" "+bird;
    }
}
