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
    public static ListNode reverseList(ListNode head) {
		if (head == null || head.next == null) return head;

		ListNode prevNode = null;
		ListNode currentNode = head;
		ListNode nextNode = head.next;

		while (nextNode != null) {
			currentNode.next = prevNode;
			prevNode = currentNode;
			currentNode = nextNode;
			nextNode = currentNode.next;
		}
		currentNode.next = prevNode;
		return currentNode;
	}
}
