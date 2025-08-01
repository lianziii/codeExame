package dayone;
/*
 * 单链表反转是将链表中每个节点的指针方向反转，使原链表的尾节点成为新的头节点，整个链表顺序颠倒。
我的实现采用了迭代法，核心思路是通过指针操作改变节点间的指向关系：
定义三个指针辅助操作：pre（当前节点的前一个节点，初始为 null）、cur（当前处理的节点，初始为头节点）、tmp（临时保存当前节点的下一个节点）
    遍历链表时，对每个节点执行三步操作：
    先用tmp记录cur.next（防止丢失后续节点）
    再将cur.next反向指向pre（完成当前节点的反转）
    最后将pre和cur指针向后移动（pre移到cur，cur移到tmp）
    当cur为 null 时，遍历结束，此时pre就是反转后链表的头节点
实现时特别注意了边界情况：
    如果输入的链表为空（head == null），直接返回 null，避免空指针异常。
从复杂度来看：
    时间复杂度是 O (n)，n 为链表长度，因为每个节点只被访问一次
    空间复杂度是 O (1)，只使用了常数个额外指针，没有占用额外空间
 */
class ListNode {
    int val;
    ListNode next;

    ListNode (int val) {
        this.val = val;
        this.next = null;
    }
}

public class reverseList {
    public static void main (String[] args) {
        int[] nums = {7, 7, 6};
        ListNode head = createListNode(nums);
        printList(head);

        ListNode res = reverseListSolutin(head);
        printList(res);
    }    

    public static ListNode createListNode (int[] nums) {
        ListNode dummy = new ListNode(-1);
        ListNode head = dummy;
        for (int i = 0; i < nums.length; i++) {
            head.next = new ListNode(nums[i]);
            head = head.next;
        }

        return dummy.next;
    }

    public static ListNode reverseListSolutin (ListNode head) {
        if (head == null) {
            return null;
        }

        ListNode pre = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode tmp = cur.next;
            cur.next = pre;
            pre = cur;
            cur = tmp;
        }

        return pre;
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
