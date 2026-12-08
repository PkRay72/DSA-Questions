class Solution {
    public String getLongestPal(String s) {
        // code here
        if(s==null || s.length()<1){
                    return "";
                }
                int start=0;
                int maxLen=1;

                for(int i=0;i<s.length();i++){
                    int left=i;
                    int right=i;
                    while(left>=0 && right<s.length()&& s.charAt(left)==s.charAt(right)){
                        int currLen=right-left+1;
                        if(currLen>maxLen){
                            maxLen=currLen;
                            start=left;
                        }
                        left--;
                        right++;
                    }
                    left=i;
                    right=i+1;
                    while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
                        int currLen=right-left+1;
                        if(currLen>maxLen){
                            maxLen=currLen;
                            start=left;
                        }
                        left--;
                        right++;
                    }
                }
                return s.substring(start,start+maxLen);
    }
}