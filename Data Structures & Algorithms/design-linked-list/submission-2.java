class MyLinkedList {

    ListNode head, tail;
    public MyLinkedList() {
        head = new ListNode();
        head.val = -1;
        tail = new ListNode();
        tail.val = -2;
        head.next = tail;
        tail.prev = head.next;
    }
    
    public int get(int index) {
        ListNode cur = nodeAtIndex(index);
        return cur == tail || cur == null?-1:cur.val;
    }
    
    public void addAtHead(int val) {
        ListNode n = new ListNode();    
        n.val = val;

        n.next = head.next;
        n.prev = head;
        head.next = n;
        n.next.prev = n;
    }
    
    public void addAtTail(int val) {
        ListNode n = new ListNode();    
        n.val = val;
        
        n.prev = tail.prev;
        n.prev.next = n;
        n.next = tail;
        tail.prev = n;
    }
    
    public void addAtIndex(int index, int val) {
        ListNode cur = nodeAtIndex(index);
        if(cur != null){
            ListNode n = new ListNode();    
            n.val = val;
            n.prev = cur.prev;
            n.prev.next = n;
            n.next = cur;
            cur.prev = n;
        }
    }
    
    public void deleteAtIndex(int index) {
        ListNode cur = nodeAtIndex(index);
        if(cur != null && cur != tail){
            cur.prev.next = cur.next;
            cur.next.prev = cur.prev;
            cur.prev = null;
            cur.next = null;
        }
    }

    private ListNode nodeAtIndex(int index){
        ListNode cur = head.next;
        for(int i = 0; i < index; i++){
            if(cur == tail){
                return null;
            }
            cur = cur.next;
        }
        return cur;
    }

    private class ListNode{
        int val;
        ListNode next;
        ListNode prev;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */