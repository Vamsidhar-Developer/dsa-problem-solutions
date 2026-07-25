package linkedlist;

/**
 * Problem: Detect whether a linked list contains a cycle.
 * Approach: Floyd's Cycle Detection (slow/fast pointers) - O(n) time, O(1) space.
 */
public class DetectCycle {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = head; // create cycle

        System.out.println("Has cycle: " + hasCycle(head)); // true
    }
}
