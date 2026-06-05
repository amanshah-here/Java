public class elseIf {
    public static void main(String[] args) {
        int x = 5, y = 7;
        int z = 9;

        if(x > y && x > z)
            System.out.println("MAX:" + x);
        else if(y > x && y > z)
            System.out.println("MAX: " + y);
        else
            System.out.println("MAX:" + z);
        
    }
}
