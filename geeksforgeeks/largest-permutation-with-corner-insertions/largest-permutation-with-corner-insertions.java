class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        // code here
        // Deque<Integer> dq =new ArrayDeque<>();
        // for(int x:arr){
        //     if(dq.isEmpty() || x>=dq.peekFirst()){
        //         dq.addFirst(x);
        //     }else{
        //         dq.addLast(x);
        //     }
        // }
        // return new ArrayList<>(dq);
        int n=arr.length;
        int [] ans=new int[2*n];
        int left=n;
        int right=n-1;
        for(int i=0;i<n;i++){
            int x=arr[i];
            if(i==0||x>=ans[left]){
                ans[--left]=x;
            }else{
                ans[++right]=x;
            }
        }
        ArrayList<Integer>res=new ArrayList<>(n);
        for(int i=left;i<=right;i++){
            res.add(ans[i]);
        }
        return res;
    }
}