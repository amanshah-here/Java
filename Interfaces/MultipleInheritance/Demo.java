
// Class - class -> extends
// interface - interface -> extends
// interface - class -> implements

interface A {

    double PI = 3.14; // * By default final and static

    void show(); // * By default public and abstract

    void config();

}

interface X {
    void run();
}

interface Y extends X {

}

class B implements A, X {
    public void show() {
        System.out.println("In Show");
    }

    public void config() {
        System.out.println("In Config");
    }

    public void run() {
        System.out.println("Running");
    }
}

public class Demo {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
        obj.config();
        obj.run();

        System.out.println(A.PI);
    }
}
