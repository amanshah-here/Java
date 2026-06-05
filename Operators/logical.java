public class logical {
    public static void main(String[] args) {
        int x = 10;
        int y = 20;

        boolean result = x > y && x != y;
        boolean result2 = x > y || x != y;

        System.out.println(result);
        System.out.println(result2);
        
        boolean isValid = true;

        System.out.println(!isValid);
        
    }
}
