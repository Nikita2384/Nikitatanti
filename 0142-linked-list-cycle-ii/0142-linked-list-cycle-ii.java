/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode Tortoise     = head;
        ListNode Hare         = head;

        while(Hare != null && Hare.next != null){
            Tortoise          = Tortoise.next;
            Hare              = Hare.next.next;

            if(Tortoise == Hare){
                Tortoise     = head;
                while(Tortoise != Hare){
                    Tortoise        = Tortoise.next;
                    Hare            = Hare.next;
                }
                if(Tortoise == Hare) return Tortoise;
            }
        }
        return null;
    }
}