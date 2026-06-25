class Mobile {
    String brand;
    int price;
    static String name;

    static {
        name = "SmartPhone";
        System.out.println("In Static");
    }

    public Mobile() {
        brand = "";
        price = 20000;
        System.out.println("In Constructor");
    }

    public void show() {
        System.out.println(brand + " : " + price + " : " + name);
    }
}

public class ConstructorDemo {
    public static void main(String[] args) throws ClassNotFoundException {

        Class.forName("Mobile");

        // Mobile obj1 = new Mobile();
        // Mobile obj2 = new Mobile();

    }

}
