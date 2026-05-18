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
    public void reorderList(ListNode head) {
        ListNode temp=head;

        int c=0;

        while(temp!=null){
            c++;
            temp=temp.next;
        }
        if(c==1)return;


        ListNode mid=null;
        temp=head;

        int x=c/2;

        while(x-- >0){
            mid=temp;
            temp=temp.next;
        }

        ListNode sh=mid.next;
        mid.next=null;

        sh=reverse(sh);

        ListNode d=new ListNode(-1);
        ListNode ref=d;

        ListNode t1=head;
        ListNode t2=sh;

        while(t1!=null){
            ref.next=t1;
            t1=t1.next;
            ref=ref.next;
            ref.next=t2;
            t2=t2.next;
            ref=ref.next;

        }
        if(t2!=null){
            ref.next=t2;
        }

    }


    public ListNode reverse(ListNode head){
        ListNode prev=null;
        while(head!=null){
            ListNode temp=head.next;
            head.next=prev;
            prev=head;
            head=temp;
        }
        return prev;
    }
}