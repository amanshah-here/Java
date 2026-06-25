
class Calc {
    final public void show() {
        System.out.println("In Calc Show");
    }

    public void add(int a, int b) {
        System.out.println(a + b);
    }
}

class AdvCalc extends Calc {

    // public void show(){
    // System.out.println("By john");
    // }
}

public class finalMethodDemo {
    public static void main(String[] args) {
        Calc obj = new Calc();
        obj.show();
        obj.add(10, 2);
    }
}
