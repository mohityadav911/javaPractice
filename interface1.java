interface calc1 {
    void add(int a, int b);
    void sub(int a, int b);
}

interface calc2 {
    int mul(int a, int b);
    int div(int a, int b);
}

class mycalc1 implements calc1, calc2 {
    public void add(int a, int b) {
        int res = a+b;
        System.out.println(res);
    }
    public void sub(int a, int b) {
        int res = a-b;
        System.out.println(res);
    }
    public int mul(int a, int b) {
        return a*b;
    }

    public int div(int a, int b) {
        return a/b;
    }
}

class myclac2 implements calc1, calc2 {
    public void add(int a, int b) {
        int n1 = a;
        int n2 = b;
        int res = n1+n2;
        System.out.println(res);
    }
    public void sub(int a, int b) {
        int n1 = a;
        int n2 = b;
        int res = n1-n2;
        System.out.println(res);
    }
    public int mul(int a, int b) {
        int n1 = a;
        int n2 = b;
        int res = n1*n2;
        return res;
    }
    public int div(int a, int b) {
        int n1 = a;
        int n2 = b;
        int res = n1/n2;
        return res;
    }
}

// class algebra {
//     public void cal(calc1 c, int a, int b) {
//         c.add(a, b);
//         c.sub(a, b);
//     }
// }

public class interface1 {
    public static void main(String[] args) {
        mycalc1 c1 = new mycalc1();
        c1.add(1, 2);
        c1.sub(5, 4);
        System.out.println(c1.mul(2, 3));
        System.out.println(c1.div(15, 5));

        myclac2 c2 = new myclac2();
        c2.add(1, 2);
        c2.sub(5, 4);
        System.out.println(c2.mul(2, 3));
        System.out.println(c2.div(15, 5));

    }
}
