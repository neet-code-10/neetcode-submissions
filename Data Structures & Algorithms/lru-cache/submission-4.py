class ListNode:
    def __init__(self, key, val):
        self.key = key
        self.val = val
        self.next = None
        self.prev = None

class LRUCache:

    def __init__(self, capacity: int):
        self.cache = {}
        self.capacity = capacity
        self.head = ListNode(-1,-1)
        self.tail = ListNode(-2,-2)
        self.head.next = self.tail
        self.tail.prev = self.head

    def get(self, key: int) -> int:
        if key not in self.cache:
            return -1
        n = self.cache[key]
        self.deleteNode(n)
        self.insertNode(n)
        return n.val

    def put(self, key: int, value: int) -> None:
        oldn = self.cache.pop(key, None)
        if oldn:
            self.deleteNode(oldn)

        n = ListNode(key, value)
        self.cache[key] = n
        self.insertNode(n)
        if len(self.cache) > self.capacity:
            deleted = self.tail.prev
            self.deleteNode(deleted)
            self.cache.pop(deleted.key)
                
    
    def insertNode(self, n:ListNode) -> None:
        n.next = self.head.next
        self.head.next = n
        n.next.prev = n
        n.prev = self.head

    def deleteNode(self, n:ListNode) -> None:
        prv = n.prev
        nxt = n.next
        prv.next = nxt
        nxt.prev = prv




