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
    public int numComponents(ListNode head, int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int x:nums){
            set.add(x);
        }
        int count=0;
        ListNode prev=head;
        if(head!=null && set.contains(prev.val)){
            count= 1;
        }
        while(prev!=null && prev.next!=null){
            ListNode aft=prev.next;
            if(set.contains(aft.val)){
                if(!set.contains(prev.val)){
                    count++;
                }
            }
            prev=prev.next;
            
        }
        return count;
    }
}