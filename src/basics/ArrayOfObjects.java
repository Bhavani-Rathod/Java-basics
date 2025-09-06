package basics;

public class ArrayOfObjects {
    public static void main(String[] args) {

        //ALl the objects created for Food class
        Food food1 = new Food("Roti");
        Food food2 = new Food("Rice");
        Food food3 = new Food("Dal");
        Food food4 = new Food("Gravy");

        Food[] array = {food1, food2, food3, food4};
        System.out.println(array[1].name);

        System.out.println();

        //Another way of creating array of Objects, adding objects manually one by one to the array
        Food[] list = new Food[4];
        list[0]=food1;
        list[1]=food2;
        list[2]=food3;
        list[3]=food4;

        System.out.printf(food1.name);

        System.out.println();
        food4.ready();

        System.out.println();
        list[2].ready();
    }
}

class Food{
    String name;

    Food(String name){
        this.name=name;
    }

    void ready(){
        System.out.printf("Your %s is ready to eat", name);
    }
}
