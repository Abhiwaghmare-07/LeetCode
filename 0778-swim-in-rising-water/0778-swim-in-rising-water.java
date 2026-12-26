class Solution {
    public boolean isPossible(int[][] grid,int i,int j,int time,boolean[][] visited){
        if(i>=grid.length || i<0 || j>=grid.length || j<0  || visited[i][j]== true || grid[i][j]>time){
            return false;
        }
        if(i==grid.length-1 && j==grid.length-1) return true;
        visited[i][j]=true;
        if(isPossible(grid,i+1,j,time,visited)) return true;
             if(isPossible(grid,i-1,j,time,visited)) return true;
                  if(isPossible(grid,i,j+1,time,visited)) return true;
                       if(isPossible(grid,i,j-1,time,visited)) return true;
                       return false;
    }
    public int swimInWater(int[][] grid) {
        int n=grid.length;
        int low=grid[0][0];
        int high=n*n-1;
        int result=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            boolean[][] visited=new boolean[n][n];
            if(isPossible(grid,0,0,mid,visited)){
                result=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return result;
    }
}