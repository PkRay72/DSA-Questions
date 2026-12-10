class Solution {
    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] intervals) {
        // // Code here
        // if(intervals==null || intervals.length <= 1){
        //           return intervals;
        //       }
               Arrays.sort(intervals,Comparator.comparingInt(a->a[0]));
               ArrayList<int[]>merged =new ArrayList<>();
               int[] current=intervals[0];
               merged.add(current);

               for(int i=1;i<intervals.length;i++){
                   int[] next=intervals[i];
                   if(next[0]<=current[1]){
                       current[1]=Math.max(current[1],next[1]);
                   }else{
                       current=next;
                       merged.add(current);
                   }
               }
               ArrayList<ArrayList<Integer>> result = new ArrayList<>();
                   for (int[] interval : merged) {
                       result.add(new ArrayList<>(Arrays.asList(interval[0], interval[1])));
                   }
                   return result;
    }
}