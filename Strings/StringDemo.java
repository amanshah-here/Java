
public class StringDemo {
    public static void main(String[] args) {
        String name = "Aman";

        name += "Shah";
        System.out.println("Name: " + name);

        System.out.println(name.charAt(1));

        System.out.println(name.concat(" is hero."));

        String s1 = "Aman";
        String s2 = "Aman";

        System.out.println(s1 == s2);
    }
}
