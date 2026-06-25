class Mobile {
    String brand;
    int price;
    static String name;

    static {
        System.out.println("In Static");
    }

    public void show() {
        System.out.println(brand + " : " + name + " : " + price);
    }

    public static void show1(Mobile obj) {
        System.out.println(obj.brand + " : " + Mobile.name + " : " + obj.price);
    }
}

public class StaticMethodDemo {
    public static void main(String[] args) {
        Mobile obj1 = new Mobile();
        obj1.brand = "Samsung";
        obj1.price = 200000;
        Mobile.name = "SmartPhone";

        Mobile obj2 = new Mobile();
        obj2.brand = "Apple";
        obj2.price = 170000;
        Mobile.name = "SmartPhone";

        obj1.show();
        obj2.show();

        Mobile.show1(obj1);
    }

}
