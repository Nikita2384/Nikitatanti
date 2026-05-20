class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode Previous     = null;
        ListNode Current      = head;

        while(Current != null){
            ListNode NextNode     = Current.next;
            Current.next          = Previous;
            Previous              = Current;
            Current               = NextNode;
        }
        return Previous;

        
    }
}