
interface A {

    double PI = 3.14; // * By default final and static

    void show(); // * By default public and abstract

    void config();

}

class B implements A {
    public void show() {
        System.out.println("In Show");
    }

    public void config() {
        System.out.println("In Config");
    }
}

public class Demo {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
        obj.config();

        System.out.println(A.PI);
    }
}
