class Computer {
    public void playMusic() {
        System.out.println("Music Playing...");
    }

    public String getMeAPen(int cost) {
        if (cost < 10) {
            return "Insufficient Money!";
        }
        System.out.println("Money returned: " + (cost - 10));
        return "Pen";
    }
}

public class Demo {
    public static void main(String[] args) {
        Computer c = new Computer();

        c.playMusic();
        System.out.println(c.getMeAPen(12));
    }
}
