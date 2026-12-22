class Solution {
    public List<Integer> majorityElement(int[] nums) {

        //BRUTE FORCE APPROACH
        // List<Integer>ls=new ArrayList<>();
        // for(int i=0;i<nums.length;i++){
        //     if(ls.size()==0 || ls.get(0)!=nums[i]){
                
        //         int count=0;
        //         for(int j=0;j<nums.length;j++){
        //             if(nums[i]==nums[j]){
        //                 count++;
        //             }
        //         }
        //             if(count>nums.length/3){
        //                 ls.add(nums[i]);
        //             }  
        //     }
        //     if(ls.size()==2) break;
        // }
        // return ls;

        
        int cnt1=0,cnt2=0;
        int el1=Integer.MIN_VALUE;
        int el2=Integer.MIN_VALUE;


        for(int i=0;i<nums.length;i++){
            if(cnt1==0 && nums[i]!=el2){
                cnt1=1;
                el1=nums[i];
            }else if(cnt2==0  && nums[i]!=el1){
                  cnt2=1;
                  el2=nums[i];
            }else if(nums[i]==el1){
                cnt1++;
            }else if(nums[i]==el2){
                cnt2++;
            }else{
                cnt1--;
                cnt2--;
            }
        }
        cnt1=0;
        cnt2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==el1) 
                cnt1++;
            else if(nums[i]==el2)
                cnt2++;
            }
            List<Integer> ls=new ArrayList<>();
            int mini=(nums.length/3)+1;
            if(cnt1>=mini) ls.add(el1);
            if(cnt2>=mini) ls.add(el2);

          
        
          return ls;
    }
}