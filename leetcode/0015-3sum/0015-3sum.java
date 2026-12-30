class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
    // Arrays.sort(nums);
    //  List<List<Integer>> ans=new ArrayList<>();
    //  Arrays.sort(nums);
    //  int n=nums.length;
    //  for(int i=0;i<n-2;i++){
    //     int a=nums[i];
    //     int req=-a;      //a+b+c=0   b+c=-a;
    //     if(i!=0 && nums[i]==nums[i-1])
    //     continue;
    //     int j=i+1;
    //     int k=n-1;
    //     while(j<k){
    //         int sum=nums[j]+nums[k];
    //         if(sum==req){
    //             List<Integer>l1=Arrays.asList(
    //                 nums[i],
    //                 nums[j],
    //                 nums[k]
    //             );
    //             ans.add(l1);
    //             j++;
    //             k--;
    //             while( j < n  && nums[j]==nums[j-1])
    //             j++;
    //             while(k>=0 && nums[k]==nums[k+1])
    //             k--;
    //         }else if(sum>req){
    //             k--;
    //         }else if(sum<req){
    //             j++;
    //         }
    //     }
    //  }    
    //   return ans;  
         // Arrays.sort(nums);
     List<List<Integer>> ans=new ArrayList<>();
     Arrays.sort(nums);
     int n=nums.length;
     for(int i=0;i<n-2;i++){
        int a=nums[i];
        int req=-a;      //a+b+c=0   b+c=-a;
        if(i!=0 && nums[i]==nums[i-1])
        continue;
        int j=i+1;
        int k=n-1;
        while(j<k){
            int sum=nums[j]+nums[k];
            if(sum==req){
                List<Integer>l1=Arrays.asList(
                    nums[i],
                    nums[j],
                    nums[k]
                );
                ans.add(l1);
                j++;
                k--;
                while( j < n  && nums[j]==nums[j-1])
                j++;
                while(k>=0 && nums[k]==nums[k+1])
                k--;
            }else if(sum>req){
                k--;
            }else if(sum<req){
                j++;
            }
        }
     }    
      return ans;
    //List<List<Integer>> result=new ArrayList<>();
        
        // if(arr==null || arr.length<3){
        //     return result;
        // }
        // int n=arr.length;
        
        // Arrays.sort(arr);
        // for(int i=0;i<n-2;i++){
        //     if(arr[i]>0){
               
        //         break;
        //     }
        //     if(i>0 && arr[i]==arr[i-1]){
        //         continue;
        //     }
        //     int left=i+1;
        //     int right=n-1;
        //     while(left<right){
        //       long  sum=(long)arr[i]+arr[left]+arr[right];
        //         if(sum==0){
        //             result.add(new ArrayList<>(List.of(arr[i],arr[left],arr[right])));
        //             left++;
        //             right--;
                    
        //             while(left<right && arr[left]==arr[left-1]){
        //                 left++;
        //             }
        //             while(left<right && arr[right]==arr[right+1]){
        //                 right--;
        //             }
        //         }else if(sum<0){
        //             left++;
        //         }else{
        //             right--;
        //         }
        //     }
        // }
        
        // return result;
    }
}