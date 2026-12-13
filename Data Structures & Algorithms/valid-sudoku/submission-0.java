class Solution {

    public boolean isValidRow(char[][] board, int i, int j, char value){
        for(int col=0; col<board[0].length; col++){
            char val = board[i][col];
            if(col != j && value == val) return false;
        }
        return true;
    }
    public boolean isValidCol(char[][] board,int i,int j, char value){
         for(int row=0; row<board[0].length; row++){
            char val = board[row][j];
            if(row != i && value == val) return false;
        }
        return true;
    }

    public boolean isValidSubBox(char[][] board, int i, int j, char value){
            int k = (i/3) * 3;
            int l = (j/3) * 3;
            for(int m=k; m<k+3;m++){
                for(int n=l; n<l+3; n++){
                    char val = board[m][n];
                    if((m != i || n != j) && value == val) return false;
                }
            }
        return true;
    }

    public boolean isValidSudoku(char[][] board) {
        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[0].length;j++){
                char value = board[i][j];
                if(value == '.') continue;
                boolean isValidRow = isValidRow(board, i,j, value);
                boolean isValidCol = isValidCol(board, i,j, value);
                boolean isValidSubBox = isValidSubBox(board, i , j , value);

                if( !isValidRow || !isValidCol || !isValidSubBox){
                    return false;
                }
            }
        }
      return true;  
    }
}
