package Calculator;
import java.util.Scanner;

public class Calculator {

    void readData() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 1st num");
        int a = sc.nextInt();
        System.out.println("Enter the 2nd num");
        int b = sc.nextInt();
        int s = a + b;
        System.out.println("Result is: " + s);
    }

    void multipleData() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 1st num");
        int a = sc.nextInt();
        System.out.println("Enter the 2nd num");
        int b = sc.nextInt();
        int s = a * b;
        System.out.println("Result is: " + s);
    }

    void subData() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 1st num");
        int a = sc.nextInt();
        System.out.println("Enter the 2nd num");
        int b = sc.nextInt();
        int s = a - b;
        System.out.println("Result is: " + s);
    }

    void divData() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 1st num");
        int a = sc.nextInt();
        System.out.println("Enter the 2nd num");
        int b = sc.nextInt();
        double s = (double) a / b;
        int s1 = a / b;
        System.out.println("Result (double) is: " + s);
        System.out.println("Result (int) is: " + s1);
    }

    void switchcase() {
        int c, a = 20, b = 30, s;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the option (1=Sum, 2=Multiply, 3=Divide, 4=Subtract): ");
        c = sc.nextInt();

        switch (c) {
            case 1:
                s = a + b;
                System.out.println("Sum is: " + s);
                break;
            case 2:
                s = a * b;
                System.out.println("Mult is: " + s);
                break;
            case 3:
                double d = (double) a / b;
                System.out.println("Div is: " + d);
                break;
            case 4:
                s = a - b;
                System.out.println("Sub is: " + s);
                break;
            default:
                System.out.println("Invalid case");
                break;
        }
    }

    void whileLoop() {
        int n = 20;
        int i = 1;
        while (i != n) {
            System.out.println("i is: " + i);
            i = i + 1;
        }
    }

    void doWhileLoop() {
        int n = 20;
        int i = 1;
        do {
            System.out.println("i is: " + i);
            i = i + 1;
        } while (i != n);
    }

    void forLoop() {
        int n = 20;
        for (int i = 1; i <= n; i++) {
            System.out.println("i is: " + i);
        }
    }

    void forLoopWithIncrement() {
        int n = 50;
        for (int i = 0; i <= n; i += 5) {
            System.out.println("i is: " + i);
        }
    }

    void forEachLoop() {
        int data[] = {12, 23, 44, 33, 56, 76, 67, 89, 65};
        for (int i : data) {
            System.out.println("i is: " + i);
        }
    }

    public static void main(String[] args) {
        Calculator obj = new Calculator();
        obj.whileLoop(); 
    }
}
