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

    public ListNode rev(ListNode curr){
        ListNode prev = null , next = null;
        while(curr!=null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head==null || head.next==null){
            return head;
        }

        ListNode temp = new ListNode(-1);
        ListNode ans = temp;
        temp.next = head;

        int i = 1;
        while(i<left && temp!=null){
            i++;
            temp = temp.next;
        }

        ListNode start = temp.next;
        temp.next = null;
        ListNode needRev = start;
        i = 0;
        while(i<right-left && start!=null){
            start = start.next;
            i++;
        }

        ListNode next = null;
        if(start!=null){
            next = start.next;
            start.next = null;
        }

        needRev = rev(needRev);
        while(needRev!=null){
            temp.next = needRev;
            needRev = needRev.next;
            temp = temp.next;
        }

        while(next!=null){
            temp.next = next;
            next = next.next;
            temp = temp.next;
        }
        return ans.next;
    }
}