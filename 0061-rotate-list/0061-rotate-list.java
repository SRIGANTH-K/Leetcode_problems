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
        if (head == null || head.next == null || k == 0) return head;
        int length = 1;
        ListNode temp = head;
        while (temp.next != null){
            temp = temp.next;
            length++;
        }
        k=k%length;
        for(int i=0;i<k;i++){
            ListNode secondlast = head;
            while(secondlast.next.next != null){
                secondlast = secondlast.next;
            }
            ListNode lastnode = secondlast.next;
            secondlast.next = null;
            lastnode.next = head;
            head = lastnode;
        }
        
        return head;
    }
}