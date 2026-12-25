class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int[] row = new int[m];
        int[] col = new int[n];
        for (int i = 0; i < indices.length; i++) {
            int r = indices[i][0];
            int c = indices[i][1];
            row[r]++;
            col[c]++;
        }
        int oddRows = 0;
        for (int i = 0; i < m; i++) {
            if ((row[i] & 1) != 0) {
                oddRows++;
            }
        }
        int oddCols = 0;
        for (int j = 0; j < n; j++) {
            if ((col[j] & 1) != 0) {
                oddCols++;
            }
        }
        int evenRows = m - oddRows;
        int evenCols = n - oddCols;
        return oddRows * evenCols + evenRows * oddCols;
    }
}