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
        int firstNonnullIdx = -1;
        for (int i = 0; i < lists.length; ++i) {
            if (lists[i] != null) {
                firstNonnullIdx = i;
                break;
            }            
        }
        if (firstNonnullIdx == -1) {
            return null;
        }
        int minIdx = firstNonnullIdx;
        for (int i = minIdx + 1; i < lists.length; ++i) {
            if (lists[i] != null && lists[i].val < lists[minIdx].val) {
                minIdx = i;
            }
        }
        ListNode res = lists[minIdx];
        lists[minIdx] = lists[minIdx].next;
        appendNodes(res, lists);
        return res;
    }

    private void appendNodes(ListNode curr, ListNode[] lists) {
        int firstNonnullIdx = -1;
        for (int i = 0; i < lists.length; ++i) {
            if (lists[i] != null) {
                firstNonnullIdx = i;
                break;
            }           
        }
        if (firstNonnullIdx == -1) {
            curr.next = null;
            return;
        }
        int minIdx = firstNonnullIdx;
        for (int i = minIdx + 1; i < lists.length; ++i) {
            if (lists[i] != null && lists[i].val < lists[minIdx].val) {
                minIdx = i;
            }
        }
        curr.next = lists[minIdx];
        lists[minIdx] = lists[minIdx].next;
        appendNodes(curr.next, lists);
    }
}


