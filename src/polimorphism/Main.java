package polimorphism;

public class Main {
    public static void main(String[] args){
        Cat cat = new Cat();
        Dog dog = new Dog();
        cat.walk();

        Animal[] list = {cat, dog};
        list[1].walk();

        for (Animal a : list){
            a.walk();
        }
    }
}
