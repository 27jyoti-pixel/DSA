class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int[] arr = new int[matrix.length*matrix.length];
        int i = 0;
        for(int j=0;j<matrix.length;j++){
            for(int l=0;l<matrix.length;l++){
                arr[i++] = matrix[j][l];
            }
        }

        Arrays.sort(arr);
        return arr[k-1];
    }
}