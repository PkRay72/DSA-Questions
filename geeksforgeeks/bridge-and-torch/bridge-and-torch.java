class Solution {
    public int minTime(int[] times) {
        // code here
        if(times == null || times.length==0){
            return 0;
        }
        int n=times.length;
        Arrays.sort(times);
        long total=0;
        int i=n-1;
        while(i>=3){
            long optionA=2L*times[0]+times[i-1]+times[i];
            long optionB=times[0]+2L*times[1]+times[i];
            total+=Math.min(optionA,optionB);
            i-=2;
        }
        if(i==2){
            total+=(long)times[0]+times[1]+times[2];
        }else if(i==1){
            total+=times[1];
            
        }else if(i==0){
            total+=times[0];
        }
        return (int)total;
    }
}