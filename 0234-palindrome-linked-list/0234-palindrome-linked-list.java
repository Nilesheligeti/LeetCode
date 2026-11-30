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
    public boolean isPalindrome(ListNode head) {
        if(head==null || head.next==null)return true;
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode secondhead=reverse(slow.next);
        ListNode firsthead=head;

        while(secondhead!=null){
            if(firsthead.val != secondhead.val)return false;
            firsthead=firsthead.next;
            secondhead=secondhead.next;
        }

        return true;
    }

    public ListNode reverse(ListNode head){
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