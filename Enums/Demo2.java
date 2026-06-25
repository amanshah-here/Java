enum Status {
    Running, Failed, Pending, Success;
}

public class Demo2 {
    public static void main(String[] args) {
        Status s = Status.Success;

        switch (s) {
            case Running -> System.out.println("All Good!");
            case Failed -> System.out.println("Try Again!");
            case Pending -> System.out.println("Please Wait!");
            default -> System.out.println("Done!");
        }

        // if (s == Status.Running) {
        // System.out.println("All Good!");
        // } else if (s == Status.Failed) {
        // System.out.println("Try Again!");
        // } else if (s == Status.Pending) {
        // System.out.println("Please Wait!");
        // } else {
        // System.out.println("Done");
        // }
    }
}
