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
        
        ListNode a = l1;
        ListNode b = l2;
        ListNode res = new ListNode(0);
        ListNode tail = res;
        res.next = tail;

        int carry = 0;
        while (a != null || b != null || carry != 0) {
            int dA = 0;
            if (a != null) {
                dA = a.val;
                a = a.next;
            }
            int dB = 0;
            if (b != null) {
                dB = b.val;
                b = b.next;
            }
            int sum = dA + dB + carry;
            carry = sum / 10;
            int val = sum >= 10 ? sum % 10: sum;
            ListNode node = new ListNode(val);
            tail.next = node;
            tail = node;
        }
        return res.next;
    }

    
}
