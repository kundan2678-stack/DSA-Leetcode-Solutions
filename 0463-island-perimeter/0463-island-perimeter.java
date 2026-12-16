class Solution {
    public int islandPerimeter(int[][] grid) {
        int perimeter = 0;
        int r = grid.length;
        int c = grid[0].length;

        for(int i = 0;i<r;i++){
            for(int j = 0; j<c;j++){
                if(grid[i][j]==1){
                    if(i==0 || grid[i-1][j]==0) //top
                        perimeter++;
                    if(i==r-1 || grid[i+1][j]==0)//down
                        perimeter++;

                    if(j==0 || grid[i][j-1]==0)//left
                        perimeter++;

                    if(j==c-1 || grid[i][j+1]==0)//right
                        perimeter++;
                }
            }
        }
    return perimeter;

        
    }
}