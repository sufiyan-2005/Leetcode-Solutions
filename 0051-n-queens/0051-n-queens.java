class Solution {
    List<List<String>> allAns = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        char board[][] = new char[n][n];

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j] = '.';
            }
        }
        nQueens(board , 0);
        return allAns;
    }

    public void nQueens(char board[][] , int row){
        if(row == board.length) {
            allAns.add(printBoard(board));
            return;
        }

        for(int col=0; col<board.length; col++){
            if(isSafe(board , row , col)){
                board[row][col] = 'Q';
                nQueens(board , row+1); //func call
                board[row][col] = '.';   // backtracking step
            }
        }
    }

    public boolean isSafe(char board[][] , int row , int col){
        //top
        for(int i=row-1; i>=0; i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }
        //top left
        for(int i=row-1 , j=col-1; i>=0 && j>=0; i--, j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        //top right
         for(int i=row-1 , j=col+1; i>=0 && j<board.length; i--, j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        return true;
    }


    public List<String> printBoard(char[][] board) {
        List<String> ans = new ArrayList<>();

        for(int i = 0; i < board.length; i++) {
            StringBuilder sb = new StringBuilder();

            for(int j = 0; j < board.length; j++) {
                sb.append(board[i][j]);
            }
            ans.add(sb.toString());
        }

        return ans;
    }
}