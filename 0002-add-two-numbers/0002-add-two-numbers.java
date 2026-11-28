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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy=new ListNode(-1);
        ListNode head=dummy;

        if(l1==null)return l2;
        if(l2==null)return l1;

        int carry=0;

        while(l1!=null || l2!=null){
            
            int sum=(l1==null? 0:l1.val)+(l2==null? 0:l2.val)+carry;
            
            carry=sum/10;
            sum=sum%10;

            dummy.next=new ListNode(sum);
            if(l1!=null)l1=l1.next;
            if(l2!=null)l2=l2.next;
            dummy=dummy.next;
        }


        if(carry > 0){
            dummy.next=new ListNode(carry);
        }

        return head.next;


    }
}