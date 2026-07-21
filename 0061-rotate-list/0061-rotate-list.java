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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null || k==0)return head;

        int n=0;
        ListNode temp=head;
        ListNode last=null;
        while(temp!=null){
            n++;
            last=temp;
            temp=temp.next;
            
        }

        k=k%n;
        if(k==0)return head;

        last.next=head;
        temp=head;

        for(int i=0;i<n-k-1;i++){
            temp=temp.next;
        }
        
        head=temp.next;
        temp.next=null;
        
        return head;
    }
}