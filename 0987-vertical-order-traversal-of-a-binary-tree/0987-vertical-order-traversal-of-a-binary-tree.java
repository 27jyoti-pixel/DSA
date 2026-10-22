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

    class Pair{
        TreeNode root;
        int row;
        int col;
        
        Pair(TreeNode root,int row,int col){
            this.root = root;
            this.row = row;
            this.col = col;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        Queue<Pair> q = new LinkedList<>();
        Pair p = new Pair(root,0,0);
        q.offer(p);

        List<int[]> l = new ArrayList<>();

        while(!q.isEmpty()){
            int sz = q.size();

            for(int i=0;i<sz;i++){
                Pair t = q.poll();
                TreeNode x = t.root;
                int row = t.row;
                int col = t.col;
                l.add(new int[]{row,col,x.val});

                if(x.left!=null){
                    q.offer(new Pair(x.left,row+1,col-1));
                }

                if(x.right!=null){
                    q.offer(new Pair(x.right,row+1,col+1));
                }
            }
        }
        
        l.sort((a,b)->{
            if(a[1]!=b[1]) return Integer.compare(a[1],b[1]);
            if(a[0]!=b[0]) return Integer.compare(a[0],b[0]);
            return Integer.compare(a[2],b[2]);
        });

        int prevCol = Integer.MIN_VALUE;
        for(int[] x : l){
            int col = x[1];
            int val = x[2];

            if(col!=prevCol){
                ans.add(new ArrayList<>());
                prevCol = col;
            }

            ans.get(ans.size()-1).add(val);
        }
        return ans;
    }
}