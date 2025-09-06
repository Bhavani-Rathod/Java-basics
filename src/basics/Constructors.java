package basics;

public class Constructors {
    public static void main(String[] args){

        Employees emp1 = new Employees("Bhavani", 25);
        Employees emp2 = new Employees("Deepak", 27);
        Employees emp3 = new Employees("Sunny", 30);

        emp1.age();
        emp2.name();
        emp3.age();

    }
}

class Employees{
    String empName;
    int age;

    Employees(String empName, int age){
        this.empName = empName;
        this.age = age;
    }

    void age(){
        System.out.println("Employee age is: "+this.age);
    }

    void name(){
        System.out.println("Employee is: "+empName);
    }
}
