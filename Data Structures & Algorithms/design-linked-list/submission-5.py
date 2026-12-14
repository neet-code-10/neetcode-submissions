
class ListNode:
    def __init__(self, val = -1, next=None):
        self.val = val
        self.next = next

class MyLinkedList:

    def __init__(self):
        self.head = ListNode()
        self.size = 0

    def get(self, index: int) -> int:
        if index >= self.size:
            return -1
        else:
            prev = self.getPrev(index)
            return prev.next.val

    def addAtHead(self, val: int) -> None:
        insert = ListNode(val)
        insert.next = self.head.next
        self.head.next = insert
        self.size += 1
        

    def addAtTail(self, val: int) -> None:
        self.addAtIndex(self.size, val)

    def addAtIndex(self, index: int, val: int) -> None:
        if index > self.size:
            return
        else:
            prev = self.getPrev(index)
            insert = ListNode(val, prev.next)
            prev.next = insert
            self.size +=1

    def deleteAtIndex(self, index: int) -> None:
        if index >= self.size:
            return
        else:
            prev = self.getPrev(index)
            delete = prev.next
            prev.next = delete.next
            delete.next = None
            self.size -=1
            
    def getPrev(self, index: int) -> ListNode:
        cur = self.head
        for _ in range(index):
            cur = cur.next
        return cur


# Your MyLinkedList object will be instantiated and called as such:
# obj = MyLinkedList()
# param_1 = obj.get(index)
# obj.addAtHead(val)
# obj.addAtTail(val)
# obj.addAtIndex(index,val)
# obj.deleteAtIndex(index)