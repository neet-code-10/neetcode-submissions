# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def mergeTwoLists(self, list1: Optional[ListNode], list2: Optional[ListNode]) -> Optional[ListNode]:
        output = ListNode(0)
        tail = output
        while list1 and list2:
            if list1.val < list2.val:
                tail.next = list1
                list1 = list1.next
                tail = tail.next
                tail.next = None
            else:
                tail.next = list2
                list2 = list2.next
                tail = tail.next
                tail.next = None
        if (list1 is None) ^ (list2 is None):
            if list1 is None:
                tail.next = list2
            else:
                tail.next = list1
        return output.next