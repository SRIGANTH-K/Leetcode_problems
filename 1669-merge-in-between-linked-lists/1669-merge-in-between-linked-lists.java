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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode x=list1;
        ListNode k=list1;
        ListNode l=list2;
        for(int i=0;i<a-1;i++)
           x=x.next;
        for(int i=0;i<b;i++)
           k=k.next;
        x.next=list2;
        while(l.next!=null)
           l=l.next;
        l.next=k.next;
        return list1;
    }
}