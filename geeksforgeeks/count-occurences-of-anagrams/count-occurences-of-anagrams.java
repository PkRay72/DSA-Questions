import java.util.Arrays;
class Solution {

    int search(String pat, String txt) {
        // code here
        int sLen=txt.length();
        int pLen=pat.length();
        
        
        if(pLen>sLen){
                  return 0;
              }
               int[] pCount=new int[26];
               int[] winCount=new int[26];

               for(int i=0;i<pLen;i++){
                   pCount[pat.charAt(i)-'a']++;
                   winCount[txt.charAt(i)-'a']++;
               }
               int result=0;
               
               if(Arrays.equals(pCount,winCount)){
                   result++;
               }
               for(int i=pLen;i<sLen;i++){
                   winCount[txt.charAt(i)-'a']++;
                   winCount[txt.charAt(i-pLen)-'a']--;
                 

                   if(Arrays.equals(pCount,winCount)){
                    //   result.add(i-pLen+1);
                    result++;
                   }
               }
               return result;
    }
}