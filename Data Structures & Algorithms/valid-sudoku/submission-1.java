public class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int row = 0; row < 9; row++) {
    
            Set<Character> seen = new HashSet<>();

            for (int col = 0; col < 9; col++) {
                char val = board[row][col];


                if (val == '.') continue;

                if (seen.contains(val)) return false;

                seen.add(val);
            }
        }

       
        for (int col = 0; col < 9; col++) {
       
            Set<Character> seen = new HashSet<>();

            for (int row = 0; row < 9; row++) {
                char val = board[row][col];

                if (val == '.') continue;

                if (seen.contains(val)) return false;

                seen.add(val);
            }
        }

  
        for (int square = 0; square < 9; square++) {
            Set<Character> seen = new HashSet<>();

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
               // (square / 3) gives the box row (0, 1, or 2); multiplying by 3 gives its starting board row (0, 3, or 6),
            // then adding local offset 'i' selects the exact row on the 9x9 board
                    int row = (square / 3) * 3 + i;

                   // (square % 3) gives the box column (0, 1, or 2); multiplying by 3 gives its starting board column (0, 3, or 6),
            // then adding local offset 'j' selects the exact column on the 9x9 board
                    int col = (square % 3) * 3 + j;

                    char val = board[row][col];

                    // Skip empty cells
                    if (val == '.') continue;

                    // Duplicate found within the current 3x3 box
                    if (seen.contains(val)) return false;

                    // Record digit as seen in this 3x3 box
                    seen.add(val);
                }
            }
        }

        // All rows, columns, and 3x3 boxes are valid
        return true;
    }
}