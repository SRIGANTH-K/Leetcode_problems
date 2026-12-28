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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        ListNode prev = head;
        ListNode curr = head.next;
        ListNode after = curr.next;
        int idx=1;
        List<Integer> res = new ArrayList<>();
        while(after != null){
            if(curr.val>prev.val && curr.val>after.val){
                res.add(idx);
            }else if(curr.val<prev.val && curr.val<after.val){
                res.add(idx);
            }
            prev = curr;
            curr = after;
            after = after.next;
            idx++;
        }
        if (res.size() < 2) {
            return new int[]{-1, -1};
        }
        int max = res.get(res.size()-1)-res.get(0);
        int min = Integer.MAX_VALUE;
        for(int i=0;i<res.size()-1;i++){
            min = Math.min(min,res.get(i+1)-res.get(i));           
        }
        int[] ans = new int[2];
        ans[0] = min;
        ans[1] = max;
        return ans;
    }
}