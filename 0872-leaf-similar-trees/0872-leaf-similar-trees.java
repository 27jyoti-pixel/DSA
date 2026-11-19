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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        LinkedHashMap<Integer,Integer> mp = new LinkedHashMap<>();
        helper(root1,mp);
        LinkedHashMap<Integer,Integer> mp2 = new LinkedHashMap<>();
        helper(root2,mp2);

        List<Integer> l = new ArrayList<>();
        for(Map.Entry<Integer,Integer> e : mp.entrySet()){
            for(int i=0;i<=e.getValue();i++){
                l.add(e.getKey());
            }
        }

        List<Integer> l2 = new ArrayList<>();
        for(Map.Entry<Integer,Integer> e2 : mp2.entrySet()){
            for(int i=0;i<=e2.getValue();i++){
                l2.add(e2.getKey());
            }
        }
        
        System.out.println(l);
        System.out.println(l2);
        return l.equals(l2);
    }

    public void helper(TreeNode root,LinkedHashMap<Integer,Integer> mp){
        if(root==null) return;
        if(root.left==null && root.right==null) mp.put(root.val,mp.getOrDefault(root.val,0)+1);
        helper(root.left,mp);
        helper(root.right,mp);
    }
}