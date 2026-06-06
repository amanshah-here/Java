class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public int mul(int a, int b) {
        return a * b;
    }

    public int div(int a, int b) {
        return a / b;
    }

    public int mod(int a, int b) {
        return a % b;
    }
}

public class calc {
    public static void main(String[] args) {
        int num1 = 5;
        int num2 = 4;
        Calculator c = new Calculator();

        System.out.println("Sum: " + c.add(num1, num2));
        System.out.println("Difference: " + c.sub(num1, num2));
        System.out.println("Product: " + c.mul(num1, num2));
        System.out.println("Quotient: " + c.div(num1, num2));
        System.out.println("Remainder: " + c.mod(num1, num2));
    }
}