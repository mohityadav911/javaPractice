// **********************Final keyword ->*************************************
// final keyword can be applied to class
// final will not participate in inheritance ie. final class cannot be parent class of any class.
// final keyword can be applied to a method
// final methods do participate in inheritance. However we cannot override the final method in child class or sub class.
// final keyword can be applied to any variable, final variable will behave like constants, means we can not assign or change their value in future.
// static variables can also be final.
// final keyword can be applied to static methods
// final keyword can not be applied in constructor.


class plane {
    final int age = 10;
    final public void fly() {
        age = 20;
        System.out.println("plane flies");

    }
}

class fighterplane extends plane {
    // public void fly() {

    // }
}

public class inheritance7 {
    public static void main(String[] args) {
        fighterplane fp = new fighterplane();
        fp.fly();
    }
}
