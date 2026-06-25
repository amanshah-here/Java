
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {
    public static void main(String[] args) {
        Set<Integer> nums = new TreeSet<Integer>();
        nums.add(11);
        nums.add(32);
        nums.add(222);
        nums.add(54);
        nums.add(4);
        nums.add(11);
        nums.add(32);

        Iterator<Integer> values = nums.iterator();

        while (values.hasNext()) {
            System.out.println(values.next());
        }

        // for (int i : nums) {
        // System.out.println(i);
        // }
    }
}
