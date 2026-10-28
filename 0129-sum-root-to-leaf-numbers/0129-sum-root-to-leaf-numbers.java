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
        List<Integer> l = new ArrayList<>();
        helper(root,sb,l);
        int ans = 0;
        for(int x : l){
            ans+=x;
        }
        return ans;
    }

    public void helper(TreeNode root,StringBuilder sb,List<Integer> l){
        if(root==null){
            return;
        }

        sb.append(root.val);

        if(root.left==null && root.right==null){
            l.add(Integer.parseInt(sb.toString()));
        }

        helper(root.left,sb,l);
        helper(root.right,sb,l);
        sb.deleteCharAt(sb.length()-1);
    }
}