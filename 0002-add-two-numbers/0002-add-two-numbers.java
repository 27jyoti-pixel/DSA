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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode t1 = l1;
        ListNode t2 = l2;
        ListNode ans = new ListNode(-1);
        ListNode finalAns = ans;
        helper(t1,t2,ans,0);
        return finalAns.next; 
    }

    public void helper(ListNode t1,ListNode t2,ListNode ans,int carry){
        if(t1==null && t2!=null){
            while(t2!=null){
                int sum = t2.val+carry;
                ans.next = new ListNode(sum%10);
                ans = ans.next;
                carry = sum/10;
                t2 = t2.next;
            }

            if(carry!=0){
                ans.next = new ListNode(carry);
            }
            return;
        }

        if(t2==null && t1!=null){
            while(t1!=null){
                int sum = t1.val+carry;
                ans.next = new ListNode(sum%10);
                ans = ans.next;
                carry = sum/10;
                t1 = t1.next;
            }

            if(carry!=0){
                ans.next = new ListNode(carry);
            }
            return;
        }

        if(t1==null && t2==null){
            if(carry!=0){
                ans.next = new ListNode(carry);
            }
            return;
        }

        if(t1!=null && t2!=null){
            int sum = t1.val+t2.val+carry;
            ans.next = new ListNode(sum%10);
            ans = ans.next;
            carry = sum/10;
        }

        if(t1!=null) t1=t1.next;
        if(t2!=null) t2=t2.next;
        helper(t1,t2,ans,carry);
    }
}