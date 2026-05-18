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
        int len=0;
        ListNode temp=head;
        while(temp!=null){
            len++;
            temp=temp.next;
        }

        temp=head;
        if(len==1)return null;
        for(int i=1;i<len-n;i++){
            temp=temp.next;
        }
        if((len-n)!=0)temp.next=temp.next.next;
        if((len-n)==0)head=temp.next;


        return head;
    }
}