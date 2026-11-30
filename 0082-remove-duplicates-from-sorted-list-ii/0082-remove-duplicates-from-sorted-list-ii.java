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
    public ListNode deleteDuplicates(ListNode head) {       
        if (head == null || head.next == null) return head;
        ListNode temp = head;
        ListNode prev = head;
        while(temp != null && temp.next != null){
            if (temp.val == temp.next.val){
                int dup = temp.val;
                while(temp!=null && temp.val == dup){
                    temp = temp.next;
                }
                if(dup != head.val)
                    prev.next = temp;
                else{
                    head = temp;
                    prev = head;
                }
            }else{
                prev = temp;
                temp = temp.next;
            }
        }
        return head;
    }
}