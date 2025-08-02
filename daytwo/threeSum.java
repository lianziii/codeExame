package daytwo;

import java.util.*;

public class threeSum {
    public static void main(String[] args) {
        int[] nums = {-1,0,1,2,-1,-4};
        List<List<Integer>> res = threeSumSolution(nums);
        System.out.println(res);
    }

    public static List<List<Integer>> threeSumSolution (int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n - 2; i++) {
            int x = nums[i];
            int j = i + 1;
            int k = n - 1;

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            if (x + nums[i + 1] + nums[i + 2] > 0) {
                break;
            }

            while (j < k) {
                int sum = x + nums[j] + nums[k];
                if (sum < 0) {
                    j++;
                } else if (sum > 0){
                    k--;
                } else {
                    ans.add(Arrays.asList(x, nums[j], nums[k]));

                    while (j < k && nums[j + 1] == nums[j]) j++;
                    while (j < k && nums[k - 1] == nums[k]) k--;
                }


                j++;
                k--;
            }
        }
        return ans;
    }

}
