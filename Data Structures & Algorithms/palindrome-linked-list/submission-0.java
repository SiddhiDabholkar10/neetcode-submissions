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
    public ListNode reverseList(ListNode head){
        if(head==null || head.next==null) return head;
        ListNode prev = null;
        ListNode iterator = head;
        while(iterator!=null){
            ListNode front = iterator.next;
            iterator.next = prev;
            prev = iterator;
            iterator = front;
        }
        return prev;
    }
    public boolean isPalindrome(ListNode head) {
        if(head==null || head.next==null){
            return true;
        }
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode second_head = reverseList(slow.next);
        slow.next=null;
        ListNode first_head = head;
        while(second_head!=null){
            if(first_head.val != second_head.val) return false;
            first_head=first_head.next;
            second_head=second_head.next;
        }
        return true;
    }
}