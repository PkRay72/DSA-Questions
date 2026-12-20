class Solution {
    public String frequencySort(String s) {
        int[] freq=new int[128];
        for(char c:s.toCharArray()) freq[c]++;
        List<Character>[] buckets=new List[s.length()+1];
        for(int c=0;c<128;c++){
            if(freq[c]>0){
                if(buckets[freq[c]]==null) buckets[freq[c]]=new ArrayList<>();
                    buckets[freq[c]].add((char)c);
                
            }
        }
        StringBuilder sb=new StringBuilder(s.length());
        for(int f=buckets.length-1;f>0;f--){
            if(buckets[f]!=null){
                for(char c:buckets[f]){
                    sb.append(String.valueOf(c).repeat(f));
                }
            }
        }
        return sb.toString();
    }
}