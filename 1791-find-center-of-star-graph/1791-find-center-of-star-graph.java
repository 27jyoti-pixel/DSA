class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        List<List<Integer>> l = new ArrayList<>();
        for(int i=0;i<=n+1;i++){
            l.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            int u = edges[i][0];
            int v = edges[i][1];

            l.get(u).add(v);
            l.get(v).add(u);
        }
        
        int[] indegree = new int[n+2];
        for(int i=0;i<l.size();i++){
            for(int v : l.get(i)){
                indegree[v]++;
            }
        }

        for(int i=0;i<n+2;i++){
            if(indegree[i]==n) return i;
        }

        return -1;
    }
}