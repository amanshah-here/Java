
class A implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hii");
            try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                System.getLogger(A.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
}

class B implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hello");
            try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                System.getLogger(B.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
}

public class MultiThreadingDemo2 {
    public static void main(String[] args) {
        Runnable obj = new A();
        Runnable obj2 = new B();

        Thread t1 = new Thread(obj);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        Runnable obj3 = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Hello Aman!!");
                try {
                    Thread.sleep(10);
                } catch (InterruptedException ex) {
                    System.getLogger(MultiThreadingDemo2.class.getName()).log(System.Logger.Level.ERROR, (String) null,
                            ex);
                }
            }
        };

        Thread t3 = new Thread(obj3);
        t3.start();
    }
}
