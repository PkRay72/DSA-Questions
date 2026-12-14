class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result=new ArrayList<>();
        int sLen=s.length();
        int pLen=p.length();

        if(pLen>sLen){
            return result;
        }
        int[] pCount=new int[26];
        int[] winCount=new int[26];

        for(int i=0;i<pLen;i++){
            pCount[p.charAt(i)-'a']++;
            winCount[s.charAt(i)-'a']++;
        }
        if(Arrays.equals(pCount,winCount)){
            result.add(0);
        }
        for(int i=pLen;i<sLen;i++){
            winCount[s.charAt(i)-'a']++;
            winCount[s.charAt(i-pLen)-'a']--;


            if(Arrays.equals(pCount,winCount)){
                result.add(i-pLen+1);
            }
        }
        return result;
    }
}