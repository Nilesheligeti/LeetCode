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
    public ListNode swapNodes(ListNode head, int k) {
        
        ListNode fast=head;
        ListNode slow=head;
        ListNode n1=head;

        for(int i=0;i<k-1;i++){
            fast=fast.next;
            n1=fast;
        }

        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }

        int c=slow.val;
        slow.val=n1.val;
        n1.val=c;

        return head;
    }
}