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
    	public  ListNode mergeTwoLists(ListNode list1, ListNode list2) {
		ListNode head = new ListNode();
		ListNode headMove = head;
		while (list1 != null && list2 != null) {
			if (list1.val < list2.val) {
				headMove.next = list1;
				ListNode t = list1.next;
				list1.next = null;
				list1 = t;
			} else {
				headMove.next = list2;
				ListNode t = list2.next;
				list2.next = null;
				list2 = t;
			}
			headMove = headMove.next;
		}
		if (list1 != null) headMove.next = list1;
		if (list2 != null) headMove.next = list2;
		return head.next;
	}
}