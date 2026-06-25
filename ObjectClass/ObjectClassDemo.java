
class Laptop {
    String model;
    int price;

    @Override
    public String toString() {
        return model + " : " + price;
    }

    public boolean equals(Laptop that) {
        return this.model.equals(that.model) && this.price == that.price;

    }
}

public class ObjectClassDemo {
    public static void main(String[] args) {
        Laptop obj1 = new Laptop();
        obj1.model = "Lenovo LOQ";
        obj1.price = 20000;
        System.out.println(obj1);

        Laptop obj2 = new Laptop();
        obj2.model = "Lenovo LOQ";
        obj2.price = 20000;

        boolean result = obj2.equals(obj1);
        System.out.println(result);
    }
}
