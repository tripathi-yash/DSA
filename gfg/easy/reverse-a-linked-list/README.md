# Reverse Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the **head** of a singly linked list, reverse the linked list and return the head of the reversed list.

 **Examples:** 

```
Input:

Output: 4 -> 3 -> 2 -> 1
Explanation: After reversing the linked list

``` ```
Input: 

Output: 8 -> 9 -> 10 -> 7 -> 2
Explanation: After reversing the linked list

``` ```
Input: 

Output: 8
Explanation:

```

## Solution

**Language:** Java  
**Runtime:** 1.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T05:01:44.532Z  

```java
/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    Node reverseList(Node head) {
        // code here
        Node left = null;
        Node curr = head;
        
        while(curr!=null){
            Node right = curr.next;
            
            curr.next = left;
            left=curr;
            curr=right;
        }
        
        return left;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reverse-a-linked-list/1)