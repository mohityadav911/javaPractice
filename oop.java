class dog {
    String name;
    int age;
    double price;

    void bark() {
        System.out.println("Dog barks");
    }
}

class calc {
    int num1;
    int num2;

    void add() {
        num1 = 10;
        num2 = 20;
        int res = num1 + num2;
        System.out.println(res);
    }

    void sub() {
        int res = num2-num1;
        System.out.println(res);
    }
}

public class oop {
    public static void main(String[] args) {
        calc c = new calc();
        c.add();
        c.sub();
    }
}
