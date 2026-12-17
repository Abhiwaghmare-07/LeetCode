class Solution {
    void island(int i,int j,char[][] grid){
        if(i<0 || i>=grid.length || j<0 || j>=grid[0].length || grid[i][j]=='0'){
            return;
        }
        grid[i][j]='0';
          island(i+1, j, grid);
        island(i-1, j, grid);
        island(i, j+1, grid);
        island(i, j-1, grid);
    }
    public int numIslands(char[][] grid) {
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1'){
                    
                    island(i,j,grid);
                              count++;
                    
                }
            }
        }
        return count;
    }
}