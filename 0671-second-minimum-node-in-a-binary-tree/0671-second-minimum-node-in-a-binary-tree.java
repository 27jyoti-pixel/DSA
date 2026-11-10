/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int findSecondMinimumValue(TreeNode root) {
        TreeSet<Integer> st = new TreeSet<>();
        helper(root,st);
        if(st.size()>=2){
            int ans = -1;
            int i = 0;
            for(int x : st){
                ans = x;
                if(i==1) return ans;
                i++;
            }
        }
        return -1;
    }

    public void helper(TreeNode root,TreeSet<Integer> st){
        if(root==null) return;
        st.add(root.val);
        helper(root.left,st);
        helper(root.right,st);
    }
}