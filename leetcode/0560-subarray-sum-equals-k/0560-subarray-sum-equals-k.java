class Solution {
    public int subarraySum(int[] nums, int k) {
        // int count=0;
        // for(int i=0;i<nums.length;i++){
        //     int sum=0;
        //     for(int j=i;j<nums.length;j++){
        //         sum+=nums[j];
        //         if(sum==k){
        //             count++;
        //         }
        //     }
        // }
        // return count;
        Map<Integer,Integer> prefixCount=new HashMap<>();
        prefixCount.put(0,1);

        int prefixSum=0;
        int count=0;

        for(int i=0;i<nums.length;i++){
            prefixSum+=nums[i];
            int needed=prefixSum-k;

            if(prefixCount.containsKey(needed)){
                count+=prefixCount.get(needed);
            }
            prefixCount.put(prefixSum,prefixCount.getOrDefault(prefixSum,0)+1);
        }
        return count;
    }
}