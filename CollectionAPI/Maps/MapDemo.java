
import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {
        Map<String, Integer> students = new HashMap<String, Integer>();
        students.put("Aman", 21);
        students.put("Abhay", 16);
        students.put("Kishan", 24);
        students.put("Bonu", 22);
        students.put("Aman", 45);

        System.out.println(students);

        System.out.println(students.keySet());
        System.out.println(students.values());

        for (String key : students.keySet()) {
            System.out.println(key + " : " + students.get(key));
        }
        // System.out.println(students.get("Aman"));
    }
}
