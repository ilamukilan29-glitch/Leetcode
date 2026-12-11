/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode slow=headA;
        ListNode fast=headB;
        while(slow!=null){
            fast=headB;
            while(fast!=null){
                if(slow==fast){
                    return slow;
                }
                fast=fast.next;
            }
            slow=slow.next;
        }
        return null;
    }
}