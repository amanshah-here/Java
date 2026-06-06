public class Array3D {
    public static void main(String[] args) {
        int nums[][][] = new int[3][4][5];

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                for (int k = 0; k < nums[i][j].length; k++) {
                    nums[i][j][k] = (int) (Math.random() * 10);
                }
            }
        }

        for (int n[][] : nums) {
            for (int n1[] : n) {
                for (int n2 : n1) {
                    System.out.print(n2 + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
