class Human {
    private String name;
    private int age;

    public Human() {
        System.out.println("In Constructor");
    }

    public Human(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

}

public class ConstructorDemo2 {
    public static void main(String[] args) {
        Human obj = new Human();
        obj.setName("Aman");
        obj.setAge(21);
        System.out.println(obj.getAge());
        System.out.println(obj.getName());

        Human obj2 = new Human("Naveen", 18);
        System.out.println(obj2.getName() + " : " + obj2.getAge());
    }
}
