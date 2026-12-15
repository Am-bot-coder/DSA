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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        if(head==null){
            return null;
        }
        if(head.next==null){
            if(n==1){
                return null;
            }
        }
        

        ListNode prev = head;
        ListNode front = head;

        for(int i =0;i<n;i++){
            front = front.next;
        }
        if(front==null){
            return head.next;
        }

        while(front.next!=null){            
            prev = prev.next;
            front = front.next;
        }

        

        ListNode temp = prev.next;
        prev.next = temp.next;
        

        return head;
    }
}