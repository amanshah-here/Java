class AmanException extends Exception {

    public AmanException(String s) {
        super(s);
    }
}

public class ThrowKeyword {
    public static void main(String[] args) {
        int i = 0;
        int j = 18;

        try {
            if (i == 0) {
                throw new AmanException("I dont want to print 0");
            }
            j /= i;
        } catch (AmanException e) {
            j /= 1;
            System.out.println("That's the default output" + e);
        }
        System.out.println(j);
    }
}
