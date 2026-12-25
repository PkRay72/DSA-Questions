class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n=grid.length;
        int m=n*n;
        int[] freq=new int[m+1];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                 freq[grid[i][j]]++;
            }
        }
        int repeat=-1;
        int missing=-1;
        for(int x=1;x<=m;x++){
            if(freq[x]==2){
                repeat=x;
            }else if(freq[x]==0){
                missing=x;
            }
        }
        return new int[]{repeat,missing};
    }
}