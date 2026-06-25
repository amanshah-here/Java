import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TryWithResources {
    public static void main(String[] args) throws IOException {
        int num = 0;

        try (BufferedReader r = new BufferedReader(new InputStreamReader(System.in));) {
            System.out.print("Enter the new Number: ");
            num = Integer.parseInt(r.readLine());
        }
    }
}
