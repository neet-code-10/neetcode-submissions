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
        if(lists.length == 0) return null;
        while(lists.length > 1){
            var mergedSize = lists.length/2 + lists.length%2;
            ListNode[] mergedLists = new ListNode[mergedSize];
            for(int i = 0; i < lists.length/2; i++){
                mergedLists[i] = merge2Lists(lists[i*2], lists[i*2+1]);
            }
            if(lists.length%2 == 1){
                mergedLists[mergedSize-1]=lists[lists.length-1];
            }
            lists = mergedLists;
        }
        return lists[0];
    }

    private ListNode merge2Lists(ListNode l1, ListNode l2){
        ListNode head = new ListNode(-1);
        ListNode cur = head;

        while(l1 != null && l2 != null){
            if(l1.val > l2.val){
                ListNode n = l2;
                l2 = n.next;
                cur.next = n;
                n.next = null;
                cur = n;
            } else {
                ListNode n = l1;
                l1 = n.next;
                cur.next = n;
                n.next = null;
                cur = n;
            }
        }
        if(l1 != null){
            cur.next = l1;
        } else if (l2 != null){
            cur.next = l2;
        }
        cur = head.next;
        head.next = null;
        return cur;
    }
}
