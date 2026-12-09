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
        ListNode dummy = head;
        for(int i=0;i<n;i++)
        {
            dummy=dummy.next;
        }
        ListNode temp=head;
        while(dummy!=null && dummy.next!=null)
        {
            dummy=dummy.next;
            temp=temp.next;
        }
        if(dummy==null)
        {
            return head.next;
        }
        temp.next=temp.next.next;
        return head;
    }
}
