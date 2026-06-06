public class Array2D {
    public static void main(String[] args) {
        int arr[][] = new int[3][4];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = (int) (Math.random() * 10);
            }
            System.out.println();
        }

        // for (int i = 0; i < 3; i++) {
        // for (int j = 0; j < 4; j++) {
        // System.out.print(arr[i][j] + " ");
        // }
        // System.out.println();
        // }

        for (int n[] : arr) {
            for (int num : n) {
                System.out.print(num + " ");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println();

        int nums[][] = new int[3][]; // Jagged array

        nums[0] = new int[3];
        nums[1] = new int[4];
        nums[2] = new int[2];

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                nums[i][j] = (int) (Math.random() * 10);
            }
        }

        for (int n[] : nums) {
            for (int num : n) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
