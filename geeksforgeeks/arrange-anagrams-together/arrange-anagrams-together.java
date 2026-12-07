class Solution {
    public ArrayList<ArrayList<String>> anagrams(String[] strs) {
        // code here
        if(strs==null || strs.length==0){
                   return new ArrayList<>();
               }
               Map<String,ArrayList<String>> map= new HashMap<>();

               for(int i=0;i<strs.length;i++){
                   String current=strs[i];
                   int[] freq=new int[26];

                   for(int j=0;j<current.length();j++){
                       char ch=current.charAt(j);
                       freq[ch-'a']++;
                   }
                   StringBuilder sb=new StringBuilder();
                   for(int k=0;k<26;k++){
                       sb.append('#');
                       sb.append(freq[k]);
                   }
                   String key=sb.toString();
                   if(!map.containsKey(key)){
                       map.put(key,new ArrayList<String>());
                   }
                   map.get(key).add(current);
               }
               return new ArrayList<>(map.values());
    }
}