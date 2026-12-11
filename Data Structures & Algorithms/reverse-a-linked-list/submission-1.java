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
    public ListNode reverseList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        // At least 2 nodes.
        ListNode revHead  = null;
        ListNode cur = head;
        ListNode next;

        do{
            // Save the next head
            next = cur.next;
            //Point current next to head of reversed list
            cur.next = revHead;
            // Current become the new head of reversed list
            revHead = cur;
            // Current updated to the head of the old list 
            cur = next;
        } while(cur != null);

        // We're on the last node
        return revHead;

    }
}
