// cannot reduce the visiblity while overriding inherited methods 
// can increase visiblity while overriding inherited methods
// the primitive return types cannot be changed
// co-varient return type are such return types when there is-A relationship
// private member of a class are never inherited, they do not take part in inheritance.


class plane {

}

class fighterplane extends plane {

}

class animal {
    public void eat(String food) {
        System.out.println("animal eats");
    }

    private void sleep() {
        System.out.println("animal is sleeping");
    }

    public plane running() {
        System.out.println("animal is running");
        plane p = new plane();
        return p;
    }
}

class tiger extends animal{
    public void eat(String food) { // overridden method
        System.out.println("tiger eats"); 
    }

    public void eat() { // it is overloaded method of child class and hence it is specilized
                        // method of child class.
    }

    protected void sleep() {
        System.out.println("tiger sleeps");
    }

    public fighterplane running() { 
        System.out.println("tiger is running");
        fighterplane fp = new fighterplane();
        return fp;
    }
}

public class inheritance5 {
    public static void main(String[] args) {
        tiger t = new tiger();
        t.sleep();
    }
}
