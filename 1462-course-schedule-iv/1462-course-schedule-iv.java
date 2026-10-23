class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        List<Boolean> ans = new ArrayList<>();

        int[][] mat = new int[numCourses][numCourses];
        for(int[] x : mat){
            Arrays.fill(x,0);
        }

        for(int i=0;i<queries.length;i++){
            ans.add(false);
        }

        if(prerequisites.length==0) return ans;

        for(int i=0;i<prerequisites.length;i++){
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];

            mat[u][v] = 1;
        }
        
        for(int k=0;k<mat.length;k++){
            for(int i=0;i<mat.length;i++){
                for(int j=0;j<mat.length;j++){
                    if(mat[i][j]==0 && mat[i][k]==1 && mat[k][j]==1){
                        mat[i][j] = 1;
                    }
                }
            }
        }   
        
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat.length;j++){
                if(i==j) {
                    mat[i][j] = 1;
                }
            }
        }

        for(int[] x : mat){
            for(int y : x){
                System.out.print(y+" ");
            }
            System.out.println();
        }
        for(int i=0;i<queries.length;i++){
            int u = queries[i][0];
            int v = queries[i][1];

            System.out.println(u);
            System.out.println(v);

            if(mat[u][v] == 1) {
                ans.set(i,true);
            }
        }

        return ans;
    }
}