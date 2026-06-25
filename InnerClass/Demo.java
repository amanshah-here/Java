
class A {
    int age;

    public void show() {
        System.out.println("In Show");
    }

    class B {
        public void config() {
            System.out.println("In config");
        }
    }

    static class C {
        public void hello() {
            System.out.println("Hello!");
        }
    }
}

public class Demo {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();

        A.B obj1 = obj.new B();
        obj1.config();

        A.C obj2 = new A.C();
        obj2.hello();

    }
}
