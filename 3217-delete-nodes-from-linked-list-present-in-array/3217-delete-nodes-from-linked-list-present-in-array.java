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
    public ListNode modifiedList(int[] nums, ListNode head) {
        ListNode temp = head;
        ListNode ans = new ListNode(-1);
        ListNode finalAns = ans;

        HashSet<Integer> st = new HashSet<>();
        for(int x : nums){
            st.add(x);
        }

        while(temp!=null){
            if(!st.contains(temp.val)){
                ans.next = new ListNode(temp.val);
                temp = temp.next;
                ans = ans.next;
            }else{
                temp = temp.next;
            }
        }

        while(temp!=null && !st.contains(temp.val)){
            ans.next = new ListNode(temp.val);
            temp = temp.next;
            ans = ans.next;
        }
        return finalAns.next;
    }
}