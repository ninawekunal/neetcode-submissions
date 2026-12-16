/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int sizeA = getSizeOfList(headA);
        int sizeB = getSizeOfList(headB);

        ListNode a = headA;
        ListNode b = headB;

        if (sizeA > sizeB) {
            while (sizeA > sizeB) {
                a = a.next;
                sizeA--;
            }

        } else if (sizeA < sizeB) {
            while (sizeB > sizeA) {
                b = b.next;
                sizeB--;
            }
        } 
        while (a != b) {
            a = a.next;
            b = b.next;
        }
        return a;
    }

    int getSizeOfList (ListNode head) {
        ListNode a = head;
        int size = a == null ? 0: 1;
        while (a != null) {
            size += 1;
            a = a.next;
        }
        return size;
    }
}