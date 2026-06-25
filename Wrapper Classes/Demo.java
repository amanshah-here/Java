
public class Demo {
    public static void main(String[] args) {
        int num = 7;
        Integer num1 = num; // * autoboxing

        int num2 = num1; // * unboxing

        System.out.println(num1);

        String str = "13";
        int num3 = Integer.parseInt(str);

        System.out.println(num3 * 2);
    }
}
