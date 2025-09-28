class ListNode {
    int val;
    Leetcode.linkedlist.ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}

public class Sortlist {  // Class name changed here

    // Function to sort the linked list
    public Leetcode.linkedlist.ListNode sortList(Leetcode.linkedlist.ListNode head) {
        if (head == null || head.next == null) return head;

        Leetcode.linkedlist.ListNode mid = getMiddle(head);
        Leetcode.linkedlist.ListNode rightHead = mid.next;
        mid.next = null; // Split the list

        Leetcode.linkedlist.ListNode left = sortList(head);
        Leetcode.linkedlist.ListNode right = sortList(rightHead);

        return merge(left, right);
    }

    private Leetcode.linkedlist.ListNode merge(Leetcode.linkedlist.ListNode l1, Leetcode.linkedlist.ListNode l2) {
        Leetcode.linkedlist.ListNode dummy = new Leetcode.linkedlist.ListNode(0);
        Leetcode.linkedlist.ListNode tail = dummy;

        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }

        tail.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }

    private Leetcode.linkedlist.ListNode getMiddle(Leetcode.linkedlist.ListNode head) {
        Leetcode.linkedlist.ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // Helper to print the list
    public void printList(Leetcode.linkedlist.ListNode head) {
        Leetcode.linkedlist.ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Sortlist list = new Sortlist();

        // Create unsorted list: 4 -> 2 -> 1 -> 3
        Leetcode.linkedlist.ListNode head = new Leetcode.linkedlist.ListNode(4);
        head.next = new Leetcode.linkedlist.ListNode(2);
        head.next.next = new Leetcode.linkedlist.ListNode(1);
        head.next.next.next = new Leetcode.linkedlist.ListNode(3);

        System.out.println("Original List:");
        list.printList(head);

        head = list.sortList(head);

        System.out.println("Sorted List:");
        list.printList(head);
    }
}
