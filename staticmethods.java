import java.util.Scanner;

class farmer {
    float amount;
    float time;
    float interest;
    static float roi;
    
    static {
        roi = 2.5f;
    }

    void acceptInput() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount");
        amount = sc.nextFloat();
        System.out.println("enter time in months");
        time = sc.nextFloat();
    }

    void compute() {
        interest = (amount*time*roi) / 100;
    }

    void display() {
        System.out.println("total interest : "+ interest);
    }
}

public class staticmethods {
    public static void main(String[] args) {
        farmer f1 = new farmer();
        f1.acceptInput();
        f1.compute();
        f1.display();
    }
}
