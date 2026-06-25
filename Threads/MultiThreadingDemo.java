
class A extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println("Hi");
            try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                System.getLogger(A.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
}

class B extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            try {
                System.out.println("Hello");
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                System.getLogger(B.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
}

public class MultiThreadingDemo {
    public static void main(String args[]) {
        A obj = new A();
        B obj1 = new B();

        obj.setPriority(Thread.MAX_PRIORITY);

        obj.start();
        try {
            Thread.sleep(2);
        } catch (InterruptedException ex) {
            System.getLogger(MultiThreadingDemo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        obj1.start();
    }
}
