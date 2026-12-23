public class Solution {
    public static int[] runningSum(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return new int[0];
        }
        int[] runSum = new int[n];

        runSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            runSum[i] = runSum[i - 1] + nums[i];
        }
        return runSum;
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 4 };
        System.out.println("Sum of Running Arrays: " + Arrays.toString(runningSum(nums)));
    }
}