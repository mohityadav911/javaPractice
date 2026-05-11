import java.util.Scanner;

public class trycatch {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the numerator for division");
            int n = sc.nextInt();
            System.out.println("Enter the denominator for division");
            int d = sc.nextInt();

            int res = n/d;
            System.out.println("res is "+res);
        }
        catch(Exception e) {
            System.out.println("Enter the non zero denominator");
        }
        
    }
}
