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
    public ListNode mergeKLists(ListNode[] lists) {

        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));

        for (ListNode node: lists) {
            if (node != null) {
                minHeap.offer(node);
            }
        }

        List<ListNode> nodes = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            ListNode current = minHeap.poll();
            nodes.add(current);
            if (current.next != null) minHeap.offer(current.next);
        }
        ListNode first = nodes.isEmpty() ? null: nodes.get(0);
        ListNode prev = first;
        for (int i = 1; i < nodes.size(); i++) {
            ListNode current = nodes.get(i);
            prev.next = current;
            prev = current;
        }
        return first;
    }
}






