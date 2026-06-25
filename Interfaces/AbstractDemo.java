
interface Computer {
    void code();
}

class Desktop implements Computer {
    public void code() {
        System.out.println("Coding Faster...");
    }
}

class Laptop implements Computer {
    public void code() {
        System.out.println("Coding..");
    }
}

class Developer {
    public void devApp(Computer comp) {
        comp.code();
    }
}

public class AbstractDemo {
    public static void main(String[] args) {
        Computer lap = new Laptop();
        Computer desk = new Desktop();

        Developer aman = new Developer();
        aman.devApp(lap);
        aman.devApp(desk);
    }
}
