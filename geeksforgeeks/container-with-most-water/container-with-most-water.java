class Solution {
    public int maxWater(int height[]) {
        // Code Here
        int ans=0;
                int n=height.length;
                int left=0;
                int right=n-1;
                while(left<right){
                    int h=Math.min(height[left],height[right]);
                    int w=right-left;
                    int areaOfWater=h*w;
                    ans=Math.max(ans,areaOfWater);
                    if(height[left]<height[right]){
                        left++;
                    }else{
                        right--;
                    }
                }
                return ans;
    }
}