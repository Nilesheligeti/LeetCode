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

        ListNode rev_list1=Rev(l1);
        ListNode rev_list2=Rev(l2);

        ListNode dummy=new ListNode(-1);
        ListNode head=dummy;

        int carry=0;
        while(rev_list1!=null || rev_list2!=null){
            int sum=((rev_list1==null)?0:rev_list1.val)+((rev_list2==null)?0:rev_list2.val)+carry;
            carry=sum/10;
            sum=sum%10;
            dummy.next=new ListNode(sum);
            if(rev_list1!=null)rev_list1=rev_list1.next;
            if(rev_list2!=null)rev_list2=rev_list2.next;
            dummy=dummy.next;
        }    


        if(carry>0){
            dummy.next=new ListNode(carry);
        }  

        return Rev(head.next); 

    }

    public ListNode Rev(ListNode list){
        ListNode prev=null;
        ListNode temp=list;
        ListNode curr=list;


        while(temp!=null){
            temp=temp.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
        return prev;
    }
}