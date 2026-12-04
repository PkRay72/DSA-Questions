class Solution {
    public void gameOfLife(int[][] board) {
        int m=board.length;
        int n=board[0].length;
        int[] dirs={-1,0,1};

        for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){
                int liveNeighbours=0;

                for(int i=0;i<dirs.length;i++){
                    for(int j=0;j<dirs.length;j++){
                        int dr=dirs[i];
                        int dc=dirs[j];

                        if(dr==0 && dc==0){
                            continue;
                        }
                        int nr=r+dr;
                        int nc=c+dc;
                        if(nr>=0 && nr<m &&nc>=0 && nc<n){
                            if(board[nr][nc]==1 || board[nr][nc] == 3){
                                liveNeighbours++;
                            }
                        }
                    }
                }
                boolean isLive=(board[r][c]==1 || board[r][c]==3);
                if(isLive){
                    if(liveNeighbours==2 || liveNeighbours==3){
                        board[r][c]=3;
                    }
                }else{
                    if(liveNeighbours==3){
                        board[r][c]=2;
                    }
                }
            }
        }
        for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){
                board[r][c]=(board[r][c]>1)?1:0;
            }
        }
    }
}