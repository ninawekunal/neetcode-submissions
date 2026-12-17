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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode a = list1;
        ListNode b = list2;
        if (a == null && b == null) return null;

        ListNode head = new ListNode(0);
        ListNode tail = head;
        head.next = tail;

        while (a != null && b != null) {
            if (a.val <= b.val) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        while (a != null) {
            tail.next = a;
            a = a.next;
            tail = tail.next;
        }
        while (b != null) {
            tail.next = b;
            b = b.next;
            tail = tail.next;
        }
        return head.next;
    }
}