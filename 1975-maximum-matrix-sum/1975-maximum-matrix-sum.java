class Solution {
    public long maxMatrixSum(int[][] matrix) {
        long sum = 0;
        int count = 0;
        int min = Integer.MAX_VALUE;
        
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] < 0) count += 1;
                
                int absVal = Math.abs(matrix[i][j]);
                sum += absVal;
                min = Math.min(min, absVal);
            }
        }
        
        if (count % 2 == 0) return sum;
        return sum - (2L * min);
    }
}