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