class LRUCache {

    private final Map<Integer, ListNode> cache;
    private final int capacity;
    private int size = 0;
    private ListNode head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>();
        tail = new ListNode(-1, -1);
        head = new ListNode(-2,-2);
        head.next = tail;
        tail.prev = head;
// System.out.println(head);
// System.out.println(tail);
    }
    
    public int get(int key) {
        ListNode n = cache.get(key);
        if(n == null)
            return -1;
        deleteNode(n);
        addNodeFirst(n);
        return n.val;
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            deleteNode(cache.get(key));
        }

        ListNode n = new ListNode(key, value);
        cache.put(key, n);
        addNodeFirst(n);
        if(cache.size()>capacity){
            ListNode del = tail.prev;
            deleteNode(del);
            cache.remove(del.key);
        }
    }

    private void addNodeFirst(ListNode n){
        n.next = head.next;
        head.next = n;
        n.prev = head;
        n.next.prev = n;
    }

    private void deleteNode(ListNode n){
        
        n.next.prev = n.prev;
        n.prev.next = n.next;
        n.next = null;
        n.prev = null;
    }

    class ListNode{
        public ListNode(int key, int val){
            this.key = key;
            this.val = val;
        }
        public String toString(){
            return (prev != null?"*":"")+
                    "<-["+key+":"+val+"]->"+
                    (next != null?"*":"");
        }
        ListNode next;
        ListNode prev;
        int val;
        int key;
    }
}
