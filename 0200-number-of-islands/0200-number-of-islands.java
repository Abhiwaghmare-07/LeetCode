class Solution {
    void island(int i,int j,char[][] grid){
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{i,j});
        while(!q.isEmpty()){
            int[] dir=q.poll();
            int r=dir[0];
            int c=dir[1];
            if(r+1<grid.length && grid[r+1][c]=='1'){
                    q.add(new int[]{r+1,c});
                    grid[r+1][c]='0';
                    
            }
            if(r-1>=0 && grid[r-1][c]=='1'){
                    q.add(new int[]{r-1,c});
                    grid[r-1][c]='0';
            }
            if(c+1<grid[0].length && grid[r][c+1]=='1'){
                    q.add(new int[]{r,c+1});
                    grid[r][c+1]='0';
            }
            if(c-1>=0 && grid[r][c-1]=='1'){
                    q.add(new int[]{r,c-1});
                    grid[r][c-1]='0';
            }
        }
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