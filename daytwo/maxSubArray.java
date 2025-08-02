package daytwo;

public class maxSubArray {
    public static void main(String[] args) {
        int[] nums = {1};
        int res = maxSubArraySolution(nums);
        System.out.println(res);
    }

    public static int maxSubArraySolution (int[] nums) {
        int n = nums.length;
        int currentMax = nums[0];
        int max = nums[0];

        for (int i = 1; i < n; i++) {
            currentMax = Math.max(currentMax + nums[i], nums[i]);
            max = Math.max(max, currentMax);
        }
        return max;
    
    }
}
