class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        int step = 1;
        while (step < left) {
            prev = prev.next;
            step = step + 1;
        }

        ListNode curr = prev.next;
        int moves = right - left;
        int count = 0;

        while (count < moves) {
            ListNode temp = curr.next;
            curr.next = temp.next;
            temp.next = prev.next;
            prev.next = temp;
            count = count + 1;
        }

        return dummy.next;
    }
}