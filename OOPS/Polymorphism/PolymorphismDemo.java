
class Calc {

    // Method Overloading : Compile Time Polymorphism
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public int power(int n, int p) {
        int res = 1;
        for (int i = 1; i <= p; i++) {
            res *= i;
        }
        return res;
    }
}

class AdvCalc extends Calc {

    // Method overriding : Runtime Polymorphism
    @Override
    public int power(int n, int p) {
        return (int) Math.pow(n, p);
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        AdvCalc obj = new AdvCalc();
        System.out.println(obj.add(1, 2));
        System.out.println(obj.add(1, 2, 3));
        System.out.println(obj.power(2, 2));
    }
}
