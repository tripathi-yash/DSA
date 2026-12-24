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
    public static ListNode reverse(ListNode head){
        ListNode left = null;
        ListNode curr = head;

        while(curr!=null){
            ListNode right = curr.next;

            curr.next = left;
            left = curr;
            curr = right;
        }

        return left;
    }

    public static ListNode copyLinkedList(ListNode head){
        ListNode head2 = new ListNode(head.val);
        head = head.next;

        ListNode temp = head2;
        while(head!=null){
            ListNode temp2 = new ListNode(head.val);

            temp.next = temp2;
            temp = temp2;
            head = head.next;
        }

        return head2;
    }

    public boolean isPalindrome(ListNode head) {

        ListNode newHead = reverse(copyLinkedList(head));

        ListNode ptr1 = head, ptr2 = newHead;
        while(ptr1!=null && ptr2!=null){
            if(ptr1.val != ptr2.val) return false;
            ptr1 = ptr1.next;
            ptr2 = ptr2.next;
        }

        if(ptr1!=null && ptr2!=null) return false;

        return true;
    }
}