class Solution {
    
    public int uniquePaths(int m, int n) {
        int[] prev= new int[n];
        for(int i=0;i<m;i++){
            int[] curr= new int[n];
            for(int j=0;j<n;j++){
               if(i==0 && j==0) curr[0]=1;

               else{
                int left=0;
                int up=prev[j];
                    if(j>0) {
                    left=curr[j-1];
                    }
                  curr[j]=up + left;
               }
            } prev= curr;
        }
        return prev[n-1];
    }
}