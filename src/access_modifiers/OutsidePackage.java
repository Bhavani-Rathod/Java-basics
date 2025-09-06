package access_modifiers;

import access_modifiers2.C;

public class OutsidePackage {
    public static void main(String[] args) {
        C c = new C();
        System.out.println(c.letter); //Its public variable
    }
}
