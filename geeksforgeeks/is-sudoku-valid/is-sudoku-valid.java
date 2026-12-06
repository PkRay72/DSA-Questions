class Solution {
    public boolean isValid(int board[][]) {
        // code here
        boolean[][] rowSeen=new boolean[9][9];
               boolean[][] colSeen=new boolean[9][9];
               boolean[][] boxSeen=new boolean[9][9];

               for(int r=0;r<9;r++){
                   for(int c=0;c<9;c++){
                       int ch=board[r][c];
                       if(ch==0){
                           continue;
                       }
                       int d=ch-1;
                       int b=(r/3)*3+(c/3);

                       if(rowSeen[r][d] || colSeen[c][d] || boxSeen[b][d]){
                           return false;
                       }
                       rowSeen[r][d]=true;
                       colSeen[c][d]=true;
                       boxSeen[b][d]=true;
                   }
               }
               return true;
    }
}