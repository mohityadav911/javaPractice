// static methods do get inherited (we can inherit static methods)
// whenever we try to override static method in child class it will hide the parent class static method, it will behave like a specialised method of child class (overriding would not occur here). *we cannot override the static method in child class.



class demo {
    static int a;
    public static void disp() {
        a = 12;
        System.out.println(a + " parent class disp function");
    }
}

class demo2 extends demo{
    public static void disp() { // method hiding
        a = 12;
        System.out.println(a + " child class disp function");
    }
}


public class inheritance6 {
    public static void main(String[] args) {
        demo d = new demo2();
        d.disp();
        System.out.println("****************************");
        demo2 d2 = new demo2();
        d2.disp();
    }
}
