class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result=new ArrayList<>();
        int sLen=s.length();
        int pLen=p.length();

        if(pLen>sLen){
            return result;
        }
        // int[] pCount=new int[26];
        // int[] winCount=new int[26];

        // for(int i=0;i<pLen;i++){
        //     pCount[p.charAt(i)-'a']++;
        //     winCount[s.charAt(i)-'a']++;
        // }
        // if(Arrays.equals(pCount,winCount)){
        //     result.add(0);
        // }
        // for(int i=pLen;i<sLen;i++){
        //     winCount[s.charAt(i)-'a']++;
        //     winCount[s.charAt(i-pLen)-'a']--;


        //     if(Arrays.equals(pCount,winCount)){
        //         result.add(i-pLen+1);
        //     }
        // }
        // return result;

        char[] sortedP=p.toCharArray();
        Arrays.sort(sortedP);

        for(int i=0;i<=sLen-pLen;i++){
            char[] window=s.substring(i,i+pLen).toCharArray();
            Arrays.sort(window);

            if(Arrays.equals(sortedP,window)){
                result.add(i);
            }
        }
        return result;
    }
}