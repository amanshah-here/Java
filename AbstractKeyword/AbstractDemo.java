
abstract class Car {
    public abstract void drive();

    public abstract void park();

    public void playMusic() {
        System.out.println("Music Playing....");
    }
}
// ? Notes:
/*
 * 1. abstract methods are the methods which are declared but not defined.
 * 2. only abstract classes can have abstract methods.
 * 3. if any class inherits the abstract class then it must implement the
 * abstract method.
 * 4. we can't create object of an abstract class but we can create references.
 */

class WagonR extends Car {
    public void drive() {
        System.out.println("Driving....");
    }

    public void park() {
        System.out.println("Parked...");
    }
}

public class AbstractDemo {
    public static void main(String[] args) {
        WagonR obj = new WagonR();
        obj.drive();
        obj.playMusic();
        obj.park();
    }
}
