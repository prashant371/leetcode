class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length ;
        int [][] dp = new int[n][m];
        return pathside(0, 0, grid , dp);
    }

    public int pathside(int i, int j, int[][] arr , int[][] dp) {

        int n = arr.length;
        int m = arr[0].length;

        if (i >= n || j >= m) {
            return Integer.MAX_VALUE;
        }
        if( dp[i][j] != 0) return dp[i][j];


        
        if (i == n-1 && j == m-1) {
            return arr[i][j];
        }

        int down = pathside(i+1, j, arr , dp);

        int right = pathside(i, j+1, arr, dp);

        dp[i][j] = arr[i][j] + Math.min(down, right);
        return dp[i][j];
    }
}