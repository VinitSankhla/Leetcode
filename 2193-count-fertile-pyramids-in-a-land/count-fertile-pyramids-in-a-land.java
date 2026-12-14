
class Solution {
    public static int countInvertedPyramids(int[][] grid){
        int rows = grid.length;
        int cols = grid[0].length;
        int result = 0;
        for(int i = 1; i < rows; i++){
            for(int j = 1; j < cols-1; j++){
                if(grid[i][j] != 0 && grid[i-1][j] != 0){
                    grid[i][j] = Math.min(grid[i-1][j], Math.min(grid[i-1][j-1], grid[i-1][j+1])) + 1;
                    result += grid[i][j] - 1;
                }
            }
        }
        return result;
    }
    public static int[][] reverse(int[][] grid){
        int top = 0;
        int bottom = grid.length-1;
        while(top<bottom){
            int[] temp = grid[top];
            grid[top] = grid[bottom];
            grid[bottom] = temp;
            top++;
            bottom--;
        }
        return grid;
    }
    public int countPyramids(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] original = new int[rows][cols];
        for(int i = 0; i < rows; i++){
            original[i] = grid[i].clone();
        }
        int result = countInvertedPyramids(grid);
        reverse(original);
        result += countInvertedPyramids(original);
        return result;
    }
}
