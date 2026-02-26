import java.util.Scanner;

public class Linear {

    
    static int extendedGCD(int a, int b, int[] result) {
        if (b == 0) {
            result[0] = 1;  
            result[1] = 0;  
            return a;       
        }

        int[] temp = new int[2];
        int gcd = extendedGCD(b, a % b, temp);

        result[0] = temp[1];
        result[1] = temp[0] - (a / b) * temp[1];

        return gcd;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a, b, c for equation (a*x + b*y = c): ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int[] result = new int[2];
        int g = extendedGCD(a, b, result);

        if (c % g != 0) {
            System.out.println("No integer solution exists.");
        } else {
            int x = result[0] * (c / g);
            int y = result[1] * (c / g);

            System.out.println("One possible solution:");
            System.out.println("x = " + x + ", y = " + y);

            System.out.println("\nGeneral solution:");
            System.out.println("x = " + x + " + " + (b / g) + " * t");
            System.out.println("y = " + y + " - " + (a / g) + " * t");
            
        }

        sc.close();
    }
}
