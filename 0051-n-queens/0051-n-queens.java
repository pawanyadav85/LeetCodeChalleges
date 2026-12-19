class Solution {
    public List<List<String>> solveNQueens(int n) {
       List<List<String>> ans = new ArrayList<>();
       char[][] chessBoard = new char[n][n];
       for(int i = 0 ;i < n ; i ++){
        Arrays.fill(chessBoard[i] , '.');
       }
       Nqueen(0,chessBoard,ans , n);
       return ans; 
    }
    public void Nqueen(int row ,char [][] chessBoard  , List<List<String>> ans , int n){
        //base condition
        if(row == n){
            List<String> list = new ArrayList<>();
            for(int i = 0 ;i < n ; i ++){
            list.add(new String(chessBoard[i]));
            }
            ans.add(list);
            return;
        }
        for(int col = 0 ; col < n ; col++){
            if(canQueen(row, col , chessBoard , n)){           // key chessbord hai ya nhi
            chessBoard[row][col] = 'Q';                            //mark kar do 
            Nqueen(row + 1,chessBoard,ans , n);               //or age baadha do 
            chessBoard[row][col] = '.';              //baktarking kar do
            }
        }
    }
    private boolean canQueen(int row, int col, char[][] chessBoard , int n ) {
        int i = row - 1;
        // check the colum
        while (i >= 0){
            if(chessBoard[i][col] == 'Q'){
                return false;
            }
            i--;
        }
        i = row - 1;
       int  j = col - 1;
       while(i >= 0 && j >= 0){
           if (chessBoard[i][j] == 'Q'){
               return false;
           }
           i--;
           j--;
       }
        i = row - 1;
          j = col + 1;
        while(i >= 0 && j < chessBoard.length){
            if (chessBoard[i][j] == 'Q'){
                return false;
            }
            i--;
            j++;
        }
        return true;
    }
}