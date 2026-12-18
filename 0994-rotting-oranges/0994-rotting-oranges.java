class Solution {
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
      
        Queue<int[]> q=new LinkedList<>();
        boolean[][] vis=new boolean[n][m];
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j,0});
                     vis[i][j]=true;
                }
            }
        }
        while(q.size()>0){
            int[] arr=q.poll();
            int i=arr[0];
            int j=arr[1];
            int k=arr[2];
           
            ans=Math.max(k,ans);
            if(i-1>=0 && vis[i-1][j]==false && grid[i-1][j]==1){
                q.add(new int[]{i-1,j,k+1});
                vis[i-1][j]=true;
            }
            if(i+1<n && vis[i+1][j]==false && grid[i+1][j]==1){
                q.add(new int[]{i+1,j,k+1});
                vis[i+1][j]=true;
            }
            if(j-1>=0 && vis[i][j-1]==false && grid[i][j-1]==1){
                q.add(new int[]{i,j-1,k+1});
                vis[i][j-1]=true;
            }
            if(j+1<m && vis[i][j+1]==false && grid[i][j+1]==1){
                q.add(new int[]{i,j+1,k+1});
                vis[i][j+1]=true;
            }

        }
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(vis[i][j]==false && grid[i][j]==1){
                    return -1;
                }
            }
        }
        return ans;
    }
}