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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode ans = new ListNode(-1);
        ListNode finalAns = ans;
        ListNode t1 = list1;
        ListNode t2 = list2;
        helper(t1,t2,ans);
        return finalAns.next;
    }

    public void helper(ListNode t1,ListNode t2,ListNode ans){
        if(t1==null){
            while(t2!=null){
                ans.next = new ListNode(t2.val);
                t2 = t2.next;
                ans = ans.next;
            }
            return;
        }

        if(t2==null){
            while(t1!=null){
                ans.next = new ListNode(t1.val);
                t1 = t1.next;
                ans = ans.next;
            }
            return;
        }

        if(t1==null && t2==null){
            return;
        }

        if(t1.val<=t2.val){
            ans.next = new ListNode(t1.val);
            ans = ans.next;
            t1 = t1.next;
        }else{
            ans.next = new ListNode(t2.val);
            ans = ans.next;
            t2 = t2.next;
        }

        helper(t1,t2,ans);
    }
}