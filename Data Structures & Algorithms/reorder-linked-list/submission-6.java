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
    public static void reorderList(ListNode head) {
		int N = 0;
		ListNode t = head;
		while (t != null) {
			N++;
			t = t.next;
		}

		int halfPoint = N / 2;
		Stack<ListNode> stack = new Stack<>();

		t = head;
		for (int i = 0; i < halfPoint; i++) {
			t = t.next;
		}
		ListNode halfNode = t.next;
		t.next = null;

		while (halfNode != null) {
			stack.push(halfNode);
			halfNode = halfNode.next;
		}

		ListNode nextPointer = head.next;
		ListNode movePointer = head;

		while (!stack.isEmpty()) {
			ListNode stackTop = stack.pop();
			movePointer.next = stackTop;
			stackTop.next = nextPointer;
			movePointer = nextPointer;
			nextPointer = nextPointer.next;
		}
	}
}