package basics;

public class ConstructorOverloading {
    public static void main(String[] args) {
        Pizza pizza = new Pizza("Corn Pizza", "veggies");

        System.out.println(pizza.name);
        System.out.println(pizza.toppings);
        pizza.bake();

        System.out.println();
        Pizza pizza2 = new Pizza("Cheese Pizza", 250);

        System.out.println();
        pizza2.bake();
    }
}

class Pizza {

    String name;
    String toppings;
    int price;

    Pizza(String pizzaName, String toppings){
        this.name=pizzaName;
        this.toppings=toppings;
    }

    Pizza(String pizzaName, int price){
        this.name = pizzaName;
        this.price = price;
        price();
    }

    void bake(){
        System.out.printf("Your pizza %s is ready: ", name);
    }

    void price(){
        System.out.printf("Your pizza costs %d rupees", price);
    }
}
