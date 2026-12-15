class Solution {
    static ArrayList<Integer> diagView(int mat[][]) {
        // code here
        ArrayList<Integer>result=new ArrayList<>();
        int m=mat.length;
               int n=mat[0].length;
              // int[] result=new int[m*n];

              for(int col=0;col<n;col++){
                  int r=0;
                  int c=col;
                  while(r<n && c>=0){
                      result.add(mat[r][c]);
                      r++;
                      c--;
                  }
              }
              for(int row=1;row<n;row++){
                  int r=row;
                  int c=n-1;
                  while(r<n && c>=0){
                      result.add(mat[r][c]);
                      r++;
                      c--;
                  }
              }
              return result;
    }
}
