class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        // code here
        long range=(long)r-l;
        if(n>2*range+1){
            return new int[]{-1};
        }
        int minPeakIdx=(int)Math.max(1L,(n-1L)-range);
        int maxPeakIdx=(int)Math.min(n-2L,range);
        
        if(minPeakIdx>maxPeakIdx){
            return new int[]{-1};
        }
        int peakIdx=minPeakIdx;
        int[] ans=new int[n];
        ans[peakIdx]=r;
        
        for(int i=peakIdx-1,val=r-1; i>=0;i--,val--){
            ans[i]=val;
            
        }
        for(int i=peakIdx+1,val=r-1; i<n;i++,val--){
            ans[i]=val;
        }
        return ans;
    }
}