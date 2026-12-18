class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n=mat.length;
        int m=mat[0].length;
        int[][] result=new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
               
                result[i][j]=n + m;
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]==0){
                    result[i][j]=0;
                }else{
                    if(i>0){
                        result[i][j]=Math.min(result[i-1][j]+1,result[i][j]);
                    }
                    if(j>0){
                        result[i][j]=Math.min(result[i][j],result[i][j-1]+1);
                    }
                }
            }
        }
        for(int i=n-1;i>=0;i--){
            for(int j=m-1;j>=0;j--){
                  if(mat[i][j]==0){
                    result[i][j]=0;
                }else{
                    if(i<n-1){
                        result[i][j]=Math.min(result[i+1][j]+1,result[i][j]);
                    }
                    if(j<m-1){
                        result[i][j]=Math.min(result[i][j],result[i][j+1]+1);
                    }
            }
        }
        }
        return result;
    }
}