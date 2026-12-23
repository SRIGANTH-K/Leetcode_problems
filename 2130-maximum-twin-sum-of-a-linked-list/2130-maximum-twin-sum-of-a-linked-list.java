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
    public int pairSum(ListNode head) {
        Stack<Integer> st = new Stack<>();
        ListNode temp = head;
        int count = 0; 
        while(temp != null){
            st.push(temp.val);
            temp = temp.next;
            count++;
        }
        int n=count/2;
        int currsum = 0;
        int maxsum = 0;
        ListNode curr = head;
        for(int i=0;i<n;i++){
            currsum = curr.val + st.pop();
            maxsum = Math.max(currsum,maxsum);
            curr = curr.next;
        }
        return maxsum;
    }
}