class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length, col = matrix[0].length;
        int low = 0, high = rows*col-1;
        while(low<=high){
            int mid = low + (high - low) / 2;
            int midrow = mid / col;
            int midcol = mid % col;
            if(target == matrix[midrow][midcol]) return true;
            else if(target < matrix[midrow][midcol]) high = mid - 1;
            else low = mid + 1;
        }
        return false;
    }
}