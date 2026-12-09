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
    public void reorderList(ListNode h1) {
        if(h1==null || h1.next==null)
        {
            return;
        }
        ListNode slow=h1;
        ListNode fast=h1;
        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode h2=slow.next;
        slow.next=null;
        h2=rev(h2);
        while(h2!=null)
        {
            ListNode next=h1.next;
            h1.next=h2;
            h2=h2.next;
            h1=h1.next;
            h1.next=next;
            h1=h1.next;
        }
    }
    public ListNode rev(ListNode head) {
        if(head==null || head.next==null)
        {
            return head;
        }
        ListNode pre=null;
        ListNode cur=head;
        while(cur!=null)
        {
            ListNode next=cur.next;
            cur.next=pre;
            pre=cur;
            cur=next;
        }
        return pre;
    }
}
