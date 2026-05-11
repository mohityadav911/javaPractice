// Inheritance refers to the process of one class aquiring properties and behavior of anothe class.
// It alsp refers to writing code as hierarchy of classes rather just one class.
// Inheritance can be achieved using extends keyword
// Inheritance promotes is-A relationship
// A class which acquires properties and behavioural of another class is refered as child class or derived class or sub class.
// A class from where another class is acquiring properties and behaviour is reffered as parent class or base class or super class.
// A class can have many classes, i.e one parent class can have multiple child classes.
// private members of a class will not get inherited. This is to ensure Encapsulation does not get affected.
// Multilevel inheritance is allowed ie. one child class can have its child and can have its own parent.
// Object class is extended if no class is extended in a class. Hence it is the parent class of all the classes.
// Multiple inheritance is not allowed in java, ie. a class cannot extends multiple classes or one child cannot have multiple parent as it will lead to ambiguity(confusion) or diamond shape problem.
// Cyclic inheritance is not allowed in java.
// Constructor do not participate in inheritance however they do get executed when we create instance of child class because of super() call present in child class constructor.



class aeroPlane {     // extends object class
    void fly() {
        System.out.println("aeroplane flies");
    }
    void landing() {
        System.out.println("aeroplane is landing");
    }
}
class cargoPlane extends aeroPlane {
}

class passengerPlane extends cargoPlane {
}

class parent {
     String name = "mohit";
    void display() {
        System.out.println("name is "+ name);
    }
}
class child extends parent {
    void display2() {
        name = "riya";
    }

}

public class inheritance {
    public static void main(String[] args) {
        cargoPlane c = new cargoPlane();
        c.fly();
        c.landing();
        
        passengerPlane p = new passengerPlane();
        p.fly();
        p.landing();
    }
}
