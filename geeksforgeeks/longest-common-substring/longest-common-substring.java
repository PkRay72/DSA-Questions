class Solution {
    public int longCommSubstr(String s1, String s2) {
        // code here
        int m=s1.length();
        int n=s2.length();
        if(m==0 || n==0){
            return 0;
        }
        if(m<n){
            String temp=s1;
            s1=s2;
            s2=temp;
            
            int t=m;
            m=n;
            n=t;
        }
        int[] dp=new int[n+1];
        int maxLen=0;
        for(int i=1;i<=m;i++){
            char c1=s1.charAt(i-1);
            for(int j=n;j>=1;j--){
                if(c1==s2.charAt(j-1)){
                    dp[j]=dp[j-1]+1;
                    if(dp[j]>maxLen){
                        maxLen=dp[j];
                    }
                }else{
                    dp[j]=0;
                }
            }
        }
        return maxLen;
    }
}