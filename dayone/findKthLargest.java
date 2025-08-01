package dayone;
import java.util.*;
/*
 *找到数组中第 k 大的元素，比如在数组 [3,2,1,5,6,4] 中，第 2 大元素是 5。这个问题本质上是要在无序数据中快速定位特定排名的元素。
我选择用最小堆来实现，核心思路是通过维护一个容量为 k 的最小堆，筛选出数组中最大的 k 个元素，堆顶就是这 k 个元素中最小的（即第 k 大元素）。
具体实现步骤：
    初始化一个最小堆（Java 的 PriorityQueue 默认是最小堆）
    遍历数组中的每个元素，依次加入堆中
    当堆的大小超过 k 时，移除堆顶元素（堆中最小的元素）
    遍历结束后，堆中恰好保留了数组中最大的 k 个元素，此时堆顶元素就是第 k 大元素
时间复杂度：O (nlogk)，每个元素入堆和出堆操作都是 O (logk)，共 n 个元素
空间复杂度：O (k)，堆中最多存储 k 个元素
 */
public class findKthLargest {
    public static void main(String[] args) {
        int[] nums = {3,2,1,5,6,4};
        int k = 2;
        int res = findKthLargestSoltion(nums, k);
        System.out.println(res);
    }

    public static int findKthLargestSoltion (int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num :nums) {
            minHeap.add(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }
}
