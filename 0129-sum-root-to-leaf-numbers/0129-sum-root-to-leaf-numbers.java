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
    public int sumNumbers(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        List<Integer> st = new ArrayList<>();
        helper(root,sb,st);
        System.out.println(st);
        int ans = 0;
        for(int x : st){
            ans+=x;
        }
        return ans;
    }

    public void helper(TreeNode root,StringBuilder sb,List<Integer> st){
        if(root==null){
            return;
        }

        sb.append(root.val);

        if(root.left==null && root.right==null){
            st.add(Integer.parseInt(sb.toString()));
        }

        helper(root.left,sb,st);
        helper(root.right,sb,st);
        sb.deleteCharAt(sb.length()-1);
    }
}