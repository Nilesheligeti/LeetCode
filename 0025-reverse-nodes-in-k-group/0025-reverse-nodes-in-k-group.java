
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        if(head==null || head.next==null || k==1)
            return head;

        int currlength=1;
        ListNode curr=head;

        while(curr.next!=null && currlength<k){
            curr=curr.next;
            currlength++;
        }

        if(currlength<k) return head;

        ListNode end=curr.next;
        curr.next=null;

        ListNode temp=reverseKGroup(end,k);

        ListNode prev=Reverse(head);

        head.next=temp;

        return prev;
    }

    ListNode Reverse(ListNode head){

        ListNode temp=head;
        ListNode prev=null;
        ListNode curr=head;

        while(temp!=null){
            temp=temp.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }

        return prev;
    }
}
