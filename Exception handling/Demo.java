
public class Demo {
    public static void main(String[] args) {
        int i = 2;
        int j = 0;
        String str = null;

        int nums[] = new int[5];

        try {
            j = 18 / i;
            System.out.println(str.length());
            System.out.println(nums[1]);
            System.out.println(nums[5]);
        } catch (ArithmeticException e) {

            System.out.println("Can't divide by Zero!!");
        } catch (ArrayIndexOutOfBoundsException e1) {
            System.out.println("Stay in your Limits..");
        } catch (Exception e) {
            System.out.println("Something went wrong!!" + e);
        } finally {
            System.out.println(j);
        }

    }
}
