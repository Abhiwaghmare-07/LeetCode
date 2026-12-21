class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n=grid.length;
        int[][] dist=new int[n][n];
        if(grid[0][0]==1 || grid[n-1][n-1]==1) return -1;

        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[2]-b[2]);

       pq.add(new int[]{0,0,1});
       dist[0][0]=1;
       while(!pq.isEmpty()){
        int[] arr=pq.poll();
        int r=arr[0];
        int c=arr[1];
        int d=arr[2];
        if(r==n-1 && c==n-1) return d;
        
          if(r-1>=0 && dist[r-1][c]==0 && grid[r-1][c]==0 ){
            dist[r-1][c]=1;
              pq.add(new int[]{r-1,c,d+1});
          }
           if(r+1<n && dist[r+1][c]==0 && grid[r+1][c]==0){
            dist[r+1][c]=1;
              pq.add(new int[]{r+1,c,d+1});
          }
           if(c-1>=0 && dist[r][c-1]==0 && grid[r][c-1]==0){
            dist[r][c-1]=1;
              pq.add(new int[]{r,c-1,d+1});
          }
           if(c+1<n && dist[r][c+1]==0 && grid[r][c+1]==0){
            dist[r][c+1]=1;
              pq.add(new int[]{r,c+1,d+1});
          }
           if(r-1>=0 && c-1 >=0 &&dist[r-1][c-1]==0 && grid[r-1][c-1]==0){
            dist[r-1][c-1]=1;
              pq.add(new int[]{r-1,c-1,d+1});
          }
          if(c+1<n && r+1<n &&dist[r+1][c+1]==0 && grid[r+1][c+1]==0){
            dist[r+1][c+1]=1;
              pq.add(new int[]{r+1,c+1,d+1});
          }
           if(r-1>=0 && c+1 <n &&dist[r-1][c+1]==0 && grid[r-1][c+1]==0){
            dist[r-1][c+1]=1;
              pq.add(new int[]{r-1,c+1,d+1});
          }
          if(r+1<n && c-1 >=0 &&dist[r+1][c-1]==0 && grid[r+1][c-1]==0){
            dist[r+1][c-1]=1;
              pq.add(new int[]{r+1,c-1,d+1});
          }
          



               }
               return -1;
    }
}