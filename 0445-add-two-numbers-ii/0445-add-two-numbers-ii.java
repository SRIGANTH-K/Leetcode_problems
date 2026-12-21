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
    public ListNode listReverse(ListNode l){
        if (l==null) return null;
        if(l.next == null) return l;
        ListNode prev = null;
        ListNode curr = l;
        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        l1 = listReverse(l1);
        l2 = listReverse(l2);
        Stack<Integer> st = new Stack<>();
        int carry = 0;
        while(l1 != null || l2 != null || carry != 0){
            int sum = carry;
            if(l1 != null){
                sum += l1.val;
                l1 = l1.next;
            }
            if(l2 != null){
                sum += l2.val;
                l2 = l2.next;
            }
            carry = sum/10;
            st.push(sum%10);
        }
        ListNode ans = new ListNode(st.pop());
        ListNode curr = ans;
        while(!st.isEmpty()){
            curr.next = new ListNode(st.pop());
            curr = curr.next;
        }
        return ans;
        
    }
}