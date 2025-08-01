package dayone;
/*
 * 将链表以每 k 个节点为一组进行翻转，如果最后剩余的节点不足 k 个，则保持原有顺序不变。
 分组迭代翻转，通过指针操作实现每组翻转及组间连接，具体步骤如下：
预处理：计算链表总长度
    先遍历一次链表获取总长度，目的是判断剩余节点是否足够组成一组（避免对不足 k 个的尾部节点进行翻转）。
初始化辅助指针
    用dummy虚拟头节点简化头组处理（避免单独处理首节点的边界情况）
    p0标记当前组的前驱节点（用于连接翻转后的组）
    prev和cur用于组内节点翻转（类似普通链表翻转的双指针）
逐组翻转流程
    当剩余节点数≥k 时，开始处理当前组：
    ① 记录当前组的头节点groupFirst（翻转后会成为组尾）
    ② 用循环翻转组内 k 个节点：通过prev和cur指针反转每个节点的指向
    ③ 连接前后节点：p0.next指向翻转后组的新头（prev），groupFirst.next指向本组的下一个节点（cur）
    ④ 更新指针：p0移到当前组的原头节点（groupFirst，作为下一组的前驱），剩余长度减去 k
    当剩余节点数 < k 时，停止处理，保持尾部节点不变
返回结果
    最终返回dummy.next（虚拟头节点的下一个节点，即新链表的头）
复杂度方面：
时间复杂度 O (n)：每个节点最多被访问两次（一次计算长度，一次翻转）
空间复杂度 O (1)：仅使用常数个指针，无额外空间开销
 
 
 
 
 */
class ListNode {
    int val;
    ListNode next;

    ListNode (int val) {
        this.val = val;
        this.next = null;
    }
}

public class reverseKGroup {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5};
        int k = 3;
        ListNode head = createListNode(nums);
        printList(head);

        ListNode res = reverseKGroupSolution(head, k);
        printList(res);
    }

    public static ListNode createListNode (int[] nums) {
        ListNode dummy = new ListNode(-1);
        ListNode head = dummy;

        for (int num : nums) {
            head.next = new ListNode(num);
            head = head.next;
        }

        return dummy.next;
    }

    public static ListNode reverseKGroupSolution (ListNode head, int k) {
        ListNode current = head;
        int len = 0;
        while (current != null) {
            len++;
            current = current.next;
        }
        
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode p0 = dummy;
        ListNode prev = null;
        ListNode cur = head;

        while (len >= k) {
            ListNode groupPre = p0;
            ListNode groupFirst = cur;

            for (int i = 0; i < k; i++) {
                ListNode tmp = cur.next;
                cur.next = prev;
                prev = cur;
                cur = tmp;
            }

            groupPre.next = prev;
            groupFirst.next = cur;

            p0 = groupFirst;
            len = len - k;
        }

        return dummy.next;
    }

    public static void printList (ListNode head) {
        if (head == null) {
            System.out.println("[]");
        }

        ListNode cur = head;
        System.out.print("[");
        while (cur != null) {
            System.out.print(cur.val);
            if (cur.next != null) {
                System.out.print(",");
            }
            cur = cur.next;
        }
        System.out.print("]");
    }
}
