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
    public int[] findMode(TreeNode root) {
        List<Integer> l = new ArrayList<>();
        helper(root,l);
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int x : l){
            mp.put(x,mp.getOrDefault(x,0)+1);
        }

        int max = Integer.MIN_VALUE;
        List<Integer> a1 = new ArrayList<>();
        Collections.sort(l,(a,b)->mp.getOrDefault(b,0)-mp.getOrDefault(a,0));

        LinkedHashSet<Integer> x = new LinkedHashSet<>();
        for(int t : l){
            x.add(t);
        }

        System.out.println(x);

        for(int t : x){
            if(mp.get(t)>=max){
                max = mp.get(t);
                a1.add(t);
            }
        }

        int[] ans = new int[a1.size()];
        for(int i=0;i<a1.size();i++){
            ans[i] = a1.get(i);
        }
        return ans;
    }

    public void helper(TreeNode root,List<Integer> l){
        if(root==null) return;
        l.add(root.val);
        helper(root.left,l);
        helper(root.right,l);
    }
}