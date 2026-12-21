class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m=heights[0].length;
        int n=heights.length;
        int[][] dist=new int[n][m];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->(a[2]-b[2]));
        for(int i=0;i<n;i++){
            Arrays.fill(dist[i],Integer.MAX_VALUE);
        }
        dist[0][0]=0;
        pq.add(new int[]{0,0,0});
        while(!pq.isEmpty()){
            int[] arr=pq.poll();
            int r=arr[0];
            int c=arr[1];
            int d=arr[2];

            if(r==n-1 && c==m-1) return d;

            if(r-1>=0){
                int effort=Math.max(d,Math.abs(heights[r-1][c]-heights[r][c]));
                if(effort<dist[r-1][c]){
                    dist[r-1][c]=effort;
                    pq.add(new int[]{r-1,c,effort});
                }
            }
            if(r+1<n){
                int effort=Math.max(d,Math.abs(heights[r+1][c]-heights[r][c]));
                if(effort<dist[r+1][c]){
                    dist[r+1][c]=effort;
                    pq.add(new int[]{r+1,c,effort});
                }
            }
            if(c-1>=0){
                int effort=Math.max(d,Math.abs(heights[r][c-1]-heights[r][c]));
                if(effort<dist[r][c-1]){
                    dist[r][c-1]=effort;
                    pq.add(new int[]{r,c-1,effort});
                }
            }
            if(c+1<m){
                int effort=Math.max(d,Math.abs(heights[r][c+1]-heights[r][c]));
                if(effort<dist[r][c+1]){
                    dist[r][c+1]=effort;
                    pq.add(new int[]{r,c+1,effort});
                }
            }
        }
         return 0;
    }
}