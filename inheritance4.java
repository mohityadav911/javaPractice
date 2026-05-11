class parent {
    int i = 10;

    void disp() {
        System.out.println(i);
    }
}
class child extends parent {
    int i = 100;
    void disp() {
        System.out.println(super.i);
    }
}

public class inheritance4 {
    public static void main(String[] args) {
        new child().disp();
    }
}
