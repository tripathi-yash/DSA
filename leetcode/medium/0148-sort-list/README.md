# Sort List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `head` of a linked list, return *the list after sorting it in **ascending order***.

 

 **Example 1:** 

```
Input: head = [4,2,1,3]
Output: [1,2,3,4]

```

 **Example 2:** 

```
Input: head = [-1,5,3,4,0]
Output: [-1,0,3,4,5]

```

 **Example 3:** 

```
Input: head = []
Output: []

```

 

 **Constraints:** 

- The number of nodes in the list is in the range `[0, 5 * 104]`.
- `-105 <= Node.val <= 105`

 

 **Follow up:** Can you sort the linked list in `O(n logn)` time and `O(1)` memory (i.e. constant space)?

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 94.21%)  
**Memory:** 58.8 MB (beats 71.68%)  
**Submitted:** 2026-12-25T11:03:57.076Z  

```java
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

    public static ListNode mergeArr(ListNode left, ListNode right){
        ListNode dummy = new ListNode(0); 
        ListNode tail = dummy;

        while(left != null && right != null){
            if(left.val <= right.val) {
                tail.next = left;
                left = left.next;
            } else{
                tail.next = right;
                right = right.next;
            }
            tail = tail.next;
        }

        if(left!=null){
            tail.next = left;
        }

        if(right!=null){
            tail.next = right;
        }

        return dummy.next;
    }

    public static ListNode mid(ListNode head){
        ListNode slow = head, fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public static ListNode mergeSort(ListNode head){

        if(head == null || head.next == null) return head;

        ListNode mid = mid(head);
        ListNode rightMid = mid.next;
        mid.next=null;

        ListNode left = mergeSort(head);
        ListNode right = mergeSort(rightMid);

        return mergeArr(left,right);
    }
    public ListNode sortList(ListNode head) {

        return mergeSort(head);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sort-list/)