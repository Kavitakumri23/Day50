package Leetcode.linkedlist;


class LListNode {
    int val;
    ListNode next;

    LListNode(int val) {
        this.val = val;
        this.next = null;
    }
}


public class ReverseList {

    // Iterative reverse
    public LListNode reverseIterative(LListNode head) {
        LListNode prev = null;
        LListNode curr = head;
        while (curr != null) {
            LListNode nextNode = curr.next; // save next
            curr.next = prev; // reverse pointer
            prev = curr; // move prev
            curr = nextNode; // move curr
        }
        return prev; // new head
    }

    // Recursive reverse
    public LListNode reverseRecursive(LListNode head) {
        if (head == null || head.next == null) return head;
        LListNode newHead = reverseRecursive(head.next);
        head.next.next = head; // reverse pointer
        head.next = null; // avoid cycle
        return newHead;
    }

    // Print linked list
    public void printList(LListNode head) {
        LListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        ReverseList listOps = new ReverseList();

        // Create linked list: 1 -> 2 -> 3 -> 4
        LListNode head = new LListNode(1);
        head.next = new LListNode(2);
        head.next.next = new LListNode(3);
        head.next.next.next = new LListNode(4);

        System.out.println("Original List:");
        listOps.printList(head);

        // Iterative reverse
        head = listOps.reverseIterative(head);
        System.out.println("Reversed List (Iterative):");
        listOps.printList(head);

        // Recursive reverse (back to original)
        head = listOps.reverseRecursive(head);
        System.out.println("Reversed Back (Recursive):");
        listOps.printList(head);
    }
}