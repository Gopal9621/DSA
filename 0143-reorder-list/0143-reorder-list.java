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
    public void reorderList(ListNode head) {
        if(head == null || head.next == null) return;

        ListNode s = head, f = head;
        while(f.next != null && f.next.next != null) {
            s = s.next;
            f = f.next.next;
        }

        ListNode p = s.next;
        s.next = null;
        ListNode prev = null;

        while(p != null) {
            ListNode t = p.next;
            p.next = prev;
            prev = p;
            p = t;
        }

        ListNode a = head, b = prev;
        while(b != null) {
            ListNode x = a.next, y = b.next;
            a.next = b;
            b.next = x;
            a = x;
            b = y;
        }
    }
}