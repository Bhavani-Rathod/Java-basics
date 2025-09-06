package access_modifiers2;

import access_modifiers.*;

public class WithinSamePackage extends OutsidePackage {
    public static void main(String[] args) {
        C c = new C();
        System.out.println(c.letter);  //Its public variable
        System.out.println(c.message);  //Its protected variable
        System.out.println(c.alphabet);  //Its default variable
        //Cannot access private variable
    }
}
