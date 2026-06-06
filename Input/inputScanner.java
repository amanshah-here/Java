import java.util.Scanner;

public class inputScanner {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String name;
        int age;
        double height;
        char sex;

        System.out.print("Enter Your name: ");
        name = s.nextLine();

        System.out.print("Enter Your age: ");
        age = s.nextInt();

        System.out.print("Enter Your height: ");
        height = s.nextDouble();

        System.out.print("Enter Your sex(M/F/O): ");
        sex = s.next().charAt(0);

        System.out.println("--- Check Your Details ---");

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Sex: " + sex);
    }
}
