class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        // code here
        List<Integer> tails=new ArrayList<>();
        for(int x:arr){
            int idx=upperBound(tails,x);
            if(idx==tails.size()){
                tails.add(x);
            }else{
                tails.set(idx,x);
            }
        }
        return tails.size();
    }
    private int upperBound(List<Integer> tails,int target){
        int low=0,high=tails.size();
        while(low<high){
            int mid=low+(high-low)/2;
            if(tails.get(mid)<=target){
                low=mid+1;
            }else{
                high=mid;
            }
        }
        return low;
    }
}