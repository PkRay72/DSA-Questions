class Solution {
    public int subarrayRanges(int[] arr) {
        // code here
        int n=arr.length;
        long sum=0;
        Deque<Integer> minStack=new ArrayDeque<>();
         Deque<Integer> maxStack=new ArrayDeque<>();
         
         for(int i=0;i<=n;i++){
             while(!minStack.isEmpty() && (i==n ||arr[minStack.peek()] >= arr[i])){
                 int mid=minStack.pop();
                 int left=minStack.isEmpty()? -1:minStack.peek();
                 sum-=(long) arr[mid]*(mid-left)*(i-mid);
             }
             minStack.push(i);
             
             while(!maxStack.isEmpty() && (i==n || arr[maxStack.peek()] <= arr[i])){
                 int mid=maxStack.pop();
                 int left=maxStack.isEmpty()?-1:maxStack.peek();
                 sum+=(long) arr[mid]*(mid-left)*(i-mid);
             }
             maxStack.push(i);
         }
         return (int) sum;
    }
}