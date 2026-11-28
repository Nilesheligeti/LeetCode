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
    public ListNode reverseList(ListNode head) {
        return Reverse(head,null);
    }

    public ListNode Reverse(ListNode curr,ListNode prev){
        if(curr==null)return prev;
        ListNode nn=curr.next;
        curr.next=prev;

        return Reverse(nn,curr);
    }
}