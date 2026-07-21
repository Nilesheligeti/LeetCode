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
    public ListNode swapPairs(ListNode head) {
        if(head==null)return null;
        ListNode curr=head;
       
        while (curr!=null && curr.next!=null){
            //ListNode temp=curr.next.next;
            int a=curr.val;
            int b=curr.next.val;
            curr.val=b;
            curr.next.val=a;
            curr=curr.next.next;
        }

        return head;
    }
}