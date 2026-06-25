@FunctionalInterface
interface A {
    void show(int i);
}

// class B implements A {
// @Override
// public void show() {
// System.out.println("In B Show");
// }
// }

public class Demo {
    public static void main(String[] args) {
        A obj = (i) -> System.out.println("In B Show" + i);

        obj.show(1);
    }
}
