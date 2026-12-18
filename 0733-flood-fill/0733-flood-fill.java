class Solution {
    public void dfs(int[][] image,int i,int j,int oldColor,int color){
        if(i>=image.length || i<0 || j>=image[0].length || j<0 ) return;
          if(image[i][j]!=oldColor) return;
       
           image[i][j]=color;
            dfs(image,i-1,j,oldColor,color);
            dfs(image,i+1,j,oldColor,color);
            dfs(image,i,j+1,oldColor,color);
            dfs(image,i,j-1,oldColor,color);
        

    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
         int oldColor=image[sr][sc];
         if(oldColor==color) return image;
        dfs(image,sr,sc,oldColor,color);
        return image;
    }
}