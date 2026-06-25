
final class Calc {
    public void show() {
        System.out.println("In Calc Show");
    }

    public void add(int a, int b) {
        System.out.println(a + b);
    }
}

// class AdvCalc extends Calc {

// }

public class FinalClassDemo {
    public static void main(String[] args) {
        Calc obj = new Calc();
        obj.show();
        obj.add(1, 2);
    }
}
