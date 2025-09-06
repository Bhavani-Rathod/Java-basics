package basics;

public class Encapsulation {
    public static void main(String[] args) {
        B b = new B();
        System.out.println(b.getMake());

        b.setYear(2002); //sets new value here
        System.out.println(b.getYear());
    }
}

class B{
    private String make = "make";
    private int year = 2000;

    //getter method
    public String getMake(){
        return make;
    }

    //setter method
    public void setYear(int year){ //setter should return void
        this.year=year;   //setting new value here
    }

    public int getYear(){
        return year;
    }
}
