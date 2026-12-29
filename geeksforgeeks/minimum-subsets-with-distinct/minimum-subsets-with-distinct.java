class Solution {
    public int minSubsets(int[] arr) {
        // code here
        Map<Integer,Integer> freq=new HashMap<>();
        int maxFreq=0;
        for(int num:arr){
            // int count=freq.getOrDefault(num,0)+1;
            // freq.put(num,count);
            int count;
            if(freq.containsKey(num)){
                count=freq.get(num)+1;
            }else{
                count=1;
            }
            freq.put(num,count);
            if(count>maxFreq){
                maxFreq=count;
            }
        }
        return maxFreq;
    }
}