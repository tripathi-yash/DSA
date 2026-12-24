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