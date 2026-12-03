class Solution {
    public static ArrayList<ArrayList<Integer>> triplets(int[] arr) {
        // code here
        ArrayList<ArrayList<Integer>> result=new ArrayList<>();
        
        if(arr==null || arr.length<3){
            return result;
        }
        int n=arr.length;
        
        Arrays.sort(arr);
        for(int i=0;i<n-2;i++){
            if(arr[i]>0){
               
                break;
            }
            if(i>0 && arr[i]==arr[i-1]){
                continue;
            }
            int left=i+1;
            int right=n-1;
            while(left<right){
              long  sum=(long)arr[i]+arr[left]+arr[right];
                if(sum==0){
                    result.add(new ArrayList<>(List.of(arr[i],arr[left],arr[right])));
                    left++;
                    right--;
                    
                    while(left<right && arr[left]==arr[left-1]){
                        left++;
                    }
                    while(left<right && arr[right]==arr[right+1]){
                        right--;
                    }
                }else if(sum<0){
                    left++;
                }else{
                    right--;
                }
            }
        }
        
        return result;
    }
}
