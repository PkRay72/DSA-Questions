class Solution {
    public int longestEqualK(int[] arr, int k) {
        // code here
        int n=arr.length;
        int left=0;
        int bestLen=0;
        long windowSum=0;
        
        Deque<Integer> maxDeque=new ArrayDeque<>();
        for(int right=0;right<n;right++){
            windowSum+=arr[right];
            while(!maxDeque.isEmpty() && arr[maxDeque.peekLast()]<=arr[right]){
                maxDeque.pollLast();
            }
            maxDeque.offerLast(right);
            while(left<=right){
                if(maxDeque.peekFirst()<left){
                    maxDeque.pollFirst();
                }
                long maxVal=arr[maxDeque.peekFirst()];
                long len=right-left+1;
                long cost=maxVal*len-windowSum;
                
                if(cost<=k){
                    break;
                }
                windowSum-=arr[left];
                left++;
            }
            bestLen=Math.max(bestLen,right-left+1);
        }
        return bestLen;
    }
}