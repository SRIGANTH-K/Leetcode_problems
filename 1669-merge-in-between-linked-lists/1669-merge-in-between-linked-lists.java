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
    public ListNode breakk;
    public ListNode last;
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        int toRemove = b-a+1;
        int counta = 0;
        ListNode prev = null;
        ListNode currl1 = list1;
        while(currl1 != null){
            prev = currl1;
            currl1 = currl1.next;
            counta++;
            if(counta==a){
                breakk = prev;
                last = breakk;
                while(toRemove>=0){
                    last = last.next;
                    toRemove--;
                }
                break;
            }
        }
        breakk.next = list2;
        ListNode currl2 = breakk.next;
        while(list2 != null){
            currl2 = list2;
            list2 = list2.next;
        }
        currl2.next = last;
        return list1;
    }
}