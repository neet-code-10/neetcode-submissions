class MyLinkedList {

    ListNode head;
    int size;
    public MyLinkedList() {
        head = new ListNode();
        size = 0;
    }
    
    public int get(int index) {
        if(index >= size) 
            return -1;
        ListNode prev = getPrevNode(index);
        return prev.next.val;
    }
    
    public void addAtHead(int val) {
        addAtIndex(0, val);
    }
    
    public void addAtTail(int val) {
        addAtIndex(size, val);
    }
    
    public void addAtIndex(int index, int val) {
        if(index > size) return;
        if(index <= size){
            ListNode prev = getPrevNode(index);
            ListNode insert = new ListNode(val);
            insert.next = prev.next;
            prev.next = insert;
        }
        size++;
    }
    
    public void deleteAtIndex(int index) {
        if(index < size){
            ListNode prev = getPrevNode(index);
            ListNode deleted = prev.next;
            prev.next = deleted.next;
            deleted.next = null;
            size--;
        }
    }

    /*
     * return the node 
     */
    private ListNode getPrevNode(int index){
        ListNode cur = head;
        for(int i = 0; i < index; i++){
            cur = cur.next;
        }
        return cur;
    }

    private class ListNode{
        public ListNode(){}
        public ListNode(int val){
            this.val = val;
        }
        int val;
        ListNode next;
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