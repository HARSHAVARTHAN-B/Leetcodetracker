// Last updated: 12/22/2026, 2:29:48 PM
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        for (int i = 0; i < left - 1; i++) {
            prev = prev.next;
        }
        ListNode curr = prev.next; 
        for (int i = 0; i < right - left; i++) {
            ListNode move = curr.next;  
            curr.next = move.next;       
            move.next = prev.next;    
            prev.next = move;           
        }
        
        return dummy.next;
    }
}