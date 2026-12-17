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
    public ListNode deleteMiddle(ListNode head) {

    if(head == null || head.next == null) return null;
    
    ListNode slow = head;
    ListNode fast = head;
    ListNode prev = null;


    while(fast != null && fast.next!=null){
        prev = slow;
        slow = slow.next;
        fast = fast.next.next;
    }
    prev.next = slow.next;
    return head;

}
}


    // ListNode temp = head;

    // int count = 0;
    // while(temp!=null){
    //     count++;
    //     temp = temp.next;
    // }
    // int middle = count/2;

    // ListNode prev = head;
    // ListNode delnode = getnode(head, middle);
    // if(delnode == head) return null;
    // while(prev != null){
    //     if(prev.next==delnode){
    //         prev.next = delnode.next;
    //         break;
    //     }
    //     prev = prev.next;
    // }
    //     return head;
    // }
    // static ListNode getnode(ListNode head, int middle){
    //     ListNode curr = head;
    //     int index = 0;

    //     while(curr != null){
    //         if(index == middle){
    //             return curr;
    //         }
    //         curr = curr.next;
    //         index++;
    //     }
    // return null;
    // }
