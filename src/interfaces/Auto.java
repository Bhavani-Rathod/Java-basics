package interfaces;

public class Auto implements TwoWheeler,ThreeWheeler{  //child class inheriting from interface
    @Override
    public void doors() {
        System.out.println("Auto has no doors");
    }

    @Override
    public void wheels() {
        System.out.println("Auto has three wheels");
    }
}
