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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1==null && list2==null)return null;

        if(list1==null)return list2;
        if(list2==null)return list1;

        ListNode t1=list1,t2=list2;
        ListNode d=new ListNode(-1);
        ListNode ref=d;

        while(t1!=null && t2!=null){
            if(t1.val < t2.val){
                ref.next=t1;
                t1=t1.next;
            }
            else{
                ref.next=t2;
                t2=t2.next;
            }
            ref=ref.next;
        }

        if(t1!=null)ref.next=t1;
        if(t2!=null)ref.next=t2;

        return d.next;
    }
}