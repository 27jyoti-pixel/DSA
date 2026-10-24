class Solution {

    int one;
    int two;

    class DSU{
        int[] parent;
        int[] size;

        DSU(int nodes){
            this.parent = new int[nodes];
            this.size = new int[nodes];
            
            for(int i=0;i<nodes;i++){
                this.parent[i] = i;
                this.size[i] = 1;
            }
        }

        public int findParent(int node){
            if(node==this.parent[node]) return node;
            this.parent[node] = findParent(this.parent[node]);
            return this.parent[node];
        }

        public void union(int node1,int node2){
            int parent1 = findParent(node1);
            int parent2 = findParent(node2);

            if(parent1==parent2){
                one = node1;
                two = node2;
                return;
            }

            if(size[parent1]<=size[parent2]){
                size[parent2]+=size[parent1];
                parent[parent1] = parent2;
            }else{
                size[parent1]+=size[parent2];
                parent[parent2] = parent1;
            }
        }
    }

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length+1;
        DSU d = new DSU(n);

        for(int i=0;i<edges.length;i++){
            d.union(edges[i][0],edges[i][1]);
        }
        return new int[]{one,two};   
    }
}