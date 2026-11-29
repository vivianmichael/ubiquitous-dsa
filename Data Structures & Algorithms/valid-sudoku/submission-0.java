class Solution {
    public boolean isValidSudoku(char[][] board) {

        for(int r=0; r<9;r++){
            Set<Character> rset= new HashSet<>();
            Set<Character> cset= new HashSet<>();
            Set<Character> bset= new HashSet<>();
            int boxRow = (r / 3) * 3;
            int boxCol = (r % 3) * 3;
            for(int c=0; c<9;c++){

                if(board[r][c] != '.'  && !rset.add(board[r][c])){
                    return false;
                }
                 if(board[c][r] != '.'  && !cset.add(board[c][r])){
                    return false;
                }

         
                char boxVal = board[boxRow + c / 3][boxCol + c % 3];

                if (boxVal != '.' && !bset.add(boxVal)) {
                    return false;
                }
            }
        }

        return true;
        
    }
}
