package other;

public class A {
    protected int marks = 100;

    public void show() {
        System.out.println("In A show");
    }
}

class Launch {
    public void abc() {
        A obj = new A();

        System.out.println(obj.marks);
    }
}