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
        ListNode prev  = null;
        ListNode cur = head;
        ListNode next = cur.next;

        //not the last node.
        while(next != null){
            //Point current next to head of reversed list
            cur.next = prev;
            // Current becomse the new head of reversed list
            prev = cur;
            // Current updated to the head of the old list 
            cur = next;
            // Update to the second node
            next = cur.next;
        }
        // We're on the last node
        cur.next = prev;
        return cur;

    }
}
