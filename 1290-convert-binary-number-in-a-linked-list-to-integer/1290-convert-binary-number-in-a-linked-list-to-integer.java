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
    public int getDecimalValue(ListNode head) {
        int i=0,ans=0;

        head=rev(head);

        while(head!=null){
            ans=ans+(head.val*(1<<i));
            head=head.next;
            i++;
        }
        return ans;
    }

    public ListNode rev(ListNode head){
          ListNode prev = null;
        ListNode curr = head;

        while(curr != null){
            ListNode next = curr.next; 
            curr.next = prev;         
            prev = curr;               
            curr = next;               
        }

        return prev;
    }
}