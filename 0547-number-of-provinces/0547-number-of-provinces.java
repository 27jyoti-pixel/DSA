class Solution {

    class DSU{
        int[] parent;
        int[] size;
        int components;

        DSU(int nodes,int[][] isConnected){
            this.parent = new int[nodes];
            this.size = new int[nodes];
            this.components = nodes;

            for(int i=0;i<nodes;i++){
                this.size[i] = 1;
            }

            for(int i=0;i<this.parent.length;i++){
                this.parent[i] = i;
            }
        }

        public int findParent(int node){
            if(node==parent[node]) return node;
            parent[node] = findParent(parent[node]);
            return parent[node];
        }


        public void union(int node1,int node2){
            int parent1 = findParent(node1);
            int parent2 = findParent(node2);

            if(parent1==parent2) return;

            components--;

            if(size[parent1]<=size[parent2]){
                parent[parent1] = parent2;
                size[parent2]+=size[parent1];
            }else if(size[parent1]>size[parent2]){
                size[parent1]+=size[parent2];
                parent[parent2] = parent1;
            }
        }
    }


    public int findCircleNum(int[][] isConnected) {
        DSU d = new DSU(isConnected.length,isConnected);
        for(int i=0;i<isConnected.length;i++){
            //  j starts from i+1 in order to avoid duplicate checks : (0,1) is same as (1,0) so avoid checking this next do not check (0,0) this also avoids self check
            for(int j=i+1;j<isConnected.length;j++){
                if(isConnected[i][j]==1) d.union(i,j);
            }
        }
        return d.components;
    }
}