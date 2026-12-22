class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        // code here
        int[] arr=new int[n+1];
        for(int i=0;i<intervals.length;i++){
            int l=intervals[i][0];
            int r=intervals[i][1];
            int count=intervals[i][2];
            
            arr[l]+=count;
            arr[r+1]-=count;
        }
        int[] ans=new int[n];
        int running=0;
        for(int i=0;i<n;i++){
            running+=arr[i];
            ans[i]=running;
        }
        return ans;
        
    }
}