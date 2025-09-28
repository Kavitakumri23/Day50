package Leetcode.linkedlist;


    class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

public class LinkedlistCycle2 {

        public static ListNode detectCycle(ListNode head) {
            if (head == null || head.next == null) return null;

            ListNode slow = head;
            ListNode fast = head;

            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;

                if (slow == fast) { // cycle detected
                    int length = lengthCycle(slow);  // calculate length
                    return findStart(head, length); // find entry node
                }
            }
            return null; // no cycle
        }

        // ✅ Find the cycle length
        private static int lengthCycle(ListNode slow) {
            ListNode temp = slow;
            int length = 0;
            do {
                temp = temp.next;
                length++;
            } while (temp != slow);
            return length;
        }

        // ✅ Find start of cycle using cycle length
        private static ListNode findStart(ListNode head, int k) {
            ListNode p1 = head;
            ListNode p2 = head;

            // move p2 ahead by k steps
            for (int i = 0; i < k; i++) {
                p2 = p2.next;
            }

            // move both pointers until they meet
            while (p1 != p2) {
                p1 = p1.next;
                p2 = p2.next;
            }
            return p1; // cycle start
        }

        public static void main(String[] args) {
            // Example: 3 -> 2 -> 0 -> -4 -> back to 2
            ListNode head = new ListNode(3);
            ListNode node2 = new ListNode(2);
            ListNode node0 = new ListNode(0);
            ListNode nodeMinus4 = new ListNode(-4);

            head.next = node2;
            node2.next = node0;
            node0.next = nodeMinus4;
            nodeMinus4.next = node2; // cycle begins at node2

            ListNode cycleStart = detectCycle(head);

            if (cycleStart != null) {
                System.out.println("Cycle begins at node with value: " + cycleStart.val);
            } else {
                System.out.println("No cycle detected.");
            }
        }
    }

