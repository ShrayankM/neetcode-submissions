/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size = 0;
        ListNode t = head;
        while (t != null) {
            size++;
            t = t.next;
        }

        int traverseCount = size - n - 1;
        if (traverseCount == 0) {
            head.next = head.next.next;
            return head;
        }

        if (traverseCount < 0) {
            return head.next;
        }
        t = head;
        for (int i = 0; i < traverseCount; i++) {
            t = t.next;
        }
        t.next = t.next.next;
        return head;
    }
}


// 1->2->3->4->5->6->7->*

// size = 7
// N - 3
// traverseNodes = size - 3 - 1 -> 7 - 3 - 1
