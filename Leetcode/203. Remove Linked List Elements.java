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
    public ListNode removeElements(ListNode head, int val) {
        if(head==null){
            return null;
        }
        if(head.next == null){
            if(head.val == val){
                return null;
            }
        }
        ListNode trav = head;
        while(trav.next!=null){
            if(trav.next.val == val){
                trav.next = trav.next.next;
            }
            else{
                trav = trav.next;
            }
        }
        if(head.val==val){
            return head.next;
        }

        return head;
    }
}