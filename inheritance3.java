class alpha {
    int a;
    int b;

    public alpha() {
        a = 10;
        b = 20;
        System.out.println("alphas zero param constructor");
    }

    public alpha(int a, int b) {
        this.a = a;
        this.b = b;
        System.out.println("alphas param constructor");
    }
}

class beta extends alpha{
    int x;
    int y;

    public beta() {
        x = 30;
        y = 40;
        System.out.println("beta zero param constructor");
    }

    public beta(int x, int y) {
        super(4, 44);
        this.x = x;
        this.y = y;
        System.out.println("beta param constructor");
    }

    void disp() {
        System.out.println(a);
        System.out.println(b);
        System.out.println(x);
        System.out.println(y);
    }
}

public class inheritance3 {
    public static void main(String[] args) {
        beta b = new beta(10, 20);
        b.disp();

        beta b1 = new beta();
        b1.disp();
    }
}
