class Solution {
    public boolean dfs(int node,boolean[] vis,boolean[] path,int[][] prerequisites){
        vis[node]=true;
        path[node]=true;
        for(int i=0;i<prerequisites.length;i++){
            if(prerequisites[i][1]==node){
                int near=prerequisites[i][0];
                if(!vis[near]){
                   if(dfs(near,vis,path,prerequisites)){
                     return true;
                   }
                }else if(path[near]==true){
                    return true;
                }
            }
            
        }
        path[node]=false;
        return  false;
    } 
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        boolean[] vis=new boolean[numCourses];
        boolean[] path=new boolean[numCourses];
        for(int i=0;i<numCourses;i++){
            if(vis[i]==false){
                if(dfs(i,vis,path,prerequisites)){
                    return false;
                }
            }
        }
        return true;
    }
}