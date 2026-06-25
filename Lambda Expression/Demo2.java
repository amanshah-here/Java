@FunctionalInterface
interface A {
    int add(int a, int b);
}

public class Demo2 {
    public static void main(String[] args) {
        A obj = (a, b) -> a + b;

        System.out.println(obj.add(10, 20));
    }
}