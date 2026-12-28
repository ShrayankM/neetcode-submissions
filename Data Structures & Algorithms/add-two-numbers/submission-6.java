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
    	public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
		ListNode dummy = new ListNode();
		ListNode t = dummy;
		int carry = 0;
		while (l1 != null && l2 != null) {
			int sum = l1.val + l2.val + carry;
			carry = sum / 10;
			sum = sum % 10;

			t.next = new ListNode(sum);
			t = t.next;
			l1 = l1.next;
			l2 = l2.next;
		}

		ListNode pending = l1 == null ? l2 : l1;
		while (pending != null) {
			int sum = pending.val + carry;
			carry = sum / 10;
			sum = sum % 10;

			t.next = new ListNode(sum);
			t = t.next;
			pending = pending.next;
		}

		while (carry > 0) {
			int sum = carry % 10;
			t.next = new ListNode(sum);
			t = t.next;

			carry = carry / 10;
		}
		return dummy.next;
	}
}
