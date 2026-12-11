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


        return recRevert(head);

    }

    private ListNode recRevert(ListNode head){
        // Separate first and the rest
        ListNode rest = head.next;
        head.next = null;
        if(rest == null) return head;

        // Recursively process the rest and 
        // prepend reversed output to the head
        ListNode rev = recRevert(rest);
        rest.next = head;
        return rev;
    }
}
