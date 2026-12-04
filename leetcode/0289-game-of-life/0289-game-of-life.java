// class Solution {
//     public void gameOfLife(int[][] board) {
//         // int m=board.length;
//         // int n=board[0].length;
//         // int[] dirs={-1,0,1};

//         // for(int r=0;r<m;r++){
//         //     for(int c=0;c<n;c++){
//         //         int liveNeighbours=0;

//         //         for(int i=0;i<dirs.length;i++){
//         //             for(int j=0;j<dirs.length;j++){
//         //                 int dr=dirs[i];
//         //                 int dc=dirs[j];

//         //                 if(dr==0 && dc==0){
//         //                     continue;
//         //                 }
//         //                 int nr=r+dr;
//         //                 int nc=c+dc;
//         //                 if(nr>=0 && nr<m &&nc>=0 && nc<n){
//         //                     if(board[nr][nc]==1 || board[nr][nc] == 3){
//         //                         liveNeighbours++;
//         //                     }
//         //                 }
//         //             }
//         //         }
//         //         boolean isLive=(board[r][c]==1 || board[r][c]==3);
//         //         if(isLive){
//         //             if(liveNeighbours==2 || liveNeighbours==3){
//         //                 board[r][c]=3;
//         //             }
//         //         }else{
//         //             if(liveNeighbours==3){
//         //                 board[r][c]=2;
//         //             }
//         //         }
//         //     }
//         // }
//         // for(int r=0;r<m;r++){
//         //     for(int c=0;c<n;c++){
//         //         board[r][c]=(board[r][c]>1)?1:0;
//         //     }
//         // }

        
//     }
// }

class Solution {
    // function to check validity of neighbor
    private boolean isValidNeighbor(int x, int y, int[][] board) {
        return (x >= 0 && x < board.length && y >= 0 && y < board[0].length);
    }

    public void gameOfLife(int[][] board) {
        int[] dx = {0, 0, 1, 1, 1, -1, -1, -1}; // 8 coordinates for neighbors
        int[] dy = {1, -1, 1, -1, 0, 0, 1, -1};

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {

                int countLiveNeighbors = 0;

                for (int i = 0; i < 8; i++) {
                    int currX = row + dx[i];
                    int currY = col + dy[i];
                    if (isValidNeighbor(currX, currY, board) && Math.abs(board[currX][currY]) == 1) {
                        countLiveNeighbors++;
                    }
                }

                if (board[row][col] == 1 && (countLiveNeighbors < 2 || countLiveNeighbors > 3)) {
                    board[row][col] = -1;
                }

                if (board[row][col] == 0 && countLiveNeighbors == 3) {
                    board[row][col] = 2;
                }
            }
        }

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (board[row][col] >= 1) {
                    board[row][col] = 1;
                } else {
                    board[row][col] = 0;
                }
            }
        }
    }
}