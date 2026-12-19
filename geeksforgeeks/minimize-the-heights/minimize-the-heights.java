class Solution {
    public int getMinDiff(int[] arr, int k) {
        // code here
        int n=arr.length;
        if(n<=1){
            return 0;
        }
        Arrays.sort(arr);
        int ans=arr[n-1]-arr[0];
        int smallest=arr[0]+k;
        int largest=arr[n-1]-k;
        
        for(int i=1;i<n;i++){
            if(arr[i]-k<0){
                continue;
            }
            int minElem=Math.min(smallest,arr[i]-k);
            int maxElem=Math.max(largest,arr[i-1]+k);
            ans=Math.min(ans,maxElem-minElem);
            
        }
        return ans;
    }
}
