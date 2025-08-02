package daytwo;

class ListNode{
    int val;
    ListNode next;

    ListNode (int val) {
        this.val = val;
        this.next = null;
    }
}

public class mergeTwoList {
    public static void main(String[] args) {
        int[] nums1 = {};
        int[] nums2 ={};

        ListNode l1 = createList(nums1);   
        printList(l1);     
        ListNode l2 = createList(nums2);
        printList(l2);
        ListNode res = mergeTwoListSolution(l1, l2);
        printList(res);
    }

    public static ListNode createList (int[] nums) {
        ListNode dummy = new ListNode(-1);
        ListNode head = dummy;
        for (int num : nums) {
            head.next = new ListNode(num);
            head = head.next;
        }

        return dummy.next;
    }

    public static ListNode mergeTwoListSolution (ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(-1);
        ListNode prev = dummy;


        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                prev.next =l1;
                l1 = l1.next; 
            } else {
                prev.next = l2;
                l2  = l2.next;
            }

            prev = prev.next;
        }

        prev.next = l1 == null ? l2 : l1;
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
