class Solution {
    public String minWindow(String s, String t) {
        int m=s.length();
        int n=t.length();

        if(m==0||n==0||m<n){
            return "";
        }
        int [] need=new int[128];
        int required=0;
        for(int i=0;i<n;i++){
            char c=t.charAt(i);
            if(need[c]==0){
                required++;
            }
            need[c]++;
        }
        int[] window=new int[128];
        int left=0;
        int bestLen=Integer.MAX_VALUE;
        int bestStart=0;

        for(int right=0;right<m;right++){
            char c=s.charAt(right);
            window[c]++;
            if(need[c]>0 && window[c]==need[c]){
                required--;
            }
            while(required==0){
                int len=right-left+1;
                if(len<bestLen){
                    bestLen=len;
                    bestStart=left;
                }
                char leftChar=s.charAt(left);
                window[leftChar]--;
                if(need[leftChar]>0 && window[leftChar]<need[leftChar]){
                    required++;
                }
                left++;
            }
        }
        return bestLen==Integer.MAX_VALUE ? "" : s.substring(bestStart,bestStart+bestLen);
    }
}