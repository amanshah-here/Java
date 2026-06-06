public class array {
    public static void main(String[] args) {
        int nums[] = { 1, 2, 3, 4 };

        System.out.println(nums[0]);
        System.out.println(nums[1]);
        System.out.println(nums[2]);
        System.out.println(nums[3]);

        // OR

        for (int i = 0; i < nums.length; i++) {
            System.out.println(nums[i]);
        }

        int nums1[] = new int[4];
        nums1[0] = 5;
        nums1[1] = 6;
        nums1[2] = 7;
        nums1[3] = 8;

        for (int i = 0; i < nums.length; i++) {
            System.out.println(nums1[i]);
        }
    }
}
