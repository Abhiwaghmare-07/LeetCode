class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        int[][] dist=new int[n+1][n+1];

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i==j){
                    dist[i][j]=0;
                }else{
                    dist[i][j]=100000000;
                }
            }
        }

        for(int[] time:times){
            int u=time[0];
            int v=time[1];
            int wt=time[2];

            dist[u][v]=wt;
        }

        for(int t=1;t<=n;t++){
            for(int i=1;i<=n;i++){
                for(int j=1;j<=n;j++){

                    dist[i][j]=Math.min(dist[i][j],
                                        dist[i][t]+dist[t][j]);
                }
            }
        }

        int ans=0;

        for(int i=1;i<=n;i++){

            if(dist[k][i]==100000000){
                return -1;
            }

            ans=Math.max(ans,dist[k][i]);
        }

        return ans;
    }
}