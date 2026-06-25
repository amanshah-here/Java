@FunctionalInterface
interface A {
    void show();
}

// class B implements A {
// @Override
// public void show() {
// System.out.println("In B Show");
// }
// }

public class Demo {
    public static void main(String[] args) {
        A obj = new A() {
            @Override
            public void show() {
                System.out.println("In B Show");
            }
        };
        obj.show();
    }
}
