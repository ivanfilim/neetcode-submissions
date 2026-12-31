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
        if (lists.length == 0) {
            return null;
        }
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
            Comparator.comparingInt(node -> node.val)
        );
        for (ListNode node : lists) {
            if (node != null) {
                minHeap.offer(node);
            }
        }
        if (minHeap.isEmpty()) {
            return null;
        }
        ListNode res = minHeap.poll();
        ListNode curr = res;
        while (!minHeap.isEmpty()) {
            if (curr.next != null) {
                minHeap.offer(curr.next);
            }
            curr.next = minHeap.poll();
            curr = curr.next;
        }
        return res;
    }
}


