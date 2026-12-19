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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) return head;

        ListNode t = head;
        int n = 1;

        while (t.next != null) {
            t = t.next;
            n++;
        }

        k %= n;
        if (k == 0) return head;

        t.next = head;

        for (int i = 0; i < n - k; i++)
            t = t.next;

        head = t.next;
        t.next = null;

        return head;
    }
}
