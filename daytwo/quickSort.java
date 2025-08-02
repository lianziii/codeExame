package daytwo;

public class quickSort {
    public static void main(String[] args) {
        int[] nums = {5,2,3,1};
        quickSortSolution(nums);
        System.out.println("\n排序后的数组：");
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }

    public static int[] quickSortSolution (int[] nums) {
        if (nums.length == 1) {
            return nums;
        }
        sortArraySolution(nums, 0, nums.length - 1);
        return nums;
    }

    public static void sortArraySolution (int[] nums, int left, int right) {
        if (left < right) {
            int index = partition(nums, left, right);
            sortArraySolution(nums, left, index - 1);
            sortArraySolution(nums, index + 1, right);
        }
    }

    public static int partition (int[] nums, int left, int right) {
        int pivot = nums[right];
        int i = left;
        int j = right;

        while (i < j) {
            while (i < j && nums[i] <= pivot) {
                i++;
            }
            if (i < j) {
                nums[j] = nums[i];
                j--;
            }

            while (i < j && nums[j] > pivot) {
                j--;
            }
            if (i < j) {
                nums[i] = nums[j];
                i++;
            }
        }
        
        nums[i] = pivot;
        return i;
    }
}
