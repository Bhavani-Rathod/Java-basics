package basics;

public class Objects {
    public static void main(String[] args) {
        Employee emp = new Employee();

        System.out.println(emp.age);
        System.out.println("Employee's height: "+ emp.height);

        emp.name();
        emp.salary();
        emp.empNo();

    }
}

class Employee{

    int empNo = 10;
    int age = 30;
    double salary = 60000.00;
    String name = "John";
    float height = 5.8f;

    void name(){
        System.out.println("Employee name: "+name);
    }

    void salary(){
        System.out.println("Your credited salary on 31st is: "+salary);
    }

    void empNo(){
        System.out.println("Your current employee number is: "+empNo);
    }
}
