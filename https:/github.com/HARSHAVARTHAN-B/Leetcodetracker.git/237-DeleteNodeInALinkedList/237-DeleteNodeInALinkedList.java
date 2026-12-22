// Last updated: 12/22/2026, 2:27:36 PM
class Solution {
    public void deleteNode(ListNode node) {
        node.val=node.next.val;
        node.next=node.next.next;
    }
}