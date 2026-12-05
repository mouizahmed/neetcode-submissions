class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character> seen = new HashSet<>();
        int n = 9; // 9x9 board

        // rows
        for (int r = 0; r < n; r++) {
            seen.clear();
            for (int c = 0; c < n; c++) {
                char val = board[r][c];
                if (val != '.' && !seen.add(val)) return false;
            }
        }

        // cols
        for (int c = 0; c < n; c++) {
            seen.clear();
            for (int r = 0; r < n; r++) {
                char val = board[r][c];
                if (val != '.' && !seen.add(val)) return false;
            }
        }

        // boxes
        int boxSize = (int) Math.sqrt(n);
        for (int br = 0; br < n; br += boxSize) {
            for (int bc = 0; bc < n; bc += boxSize) {
                seen.clear();
                for (int r = br; r < br + boxSize; r++) {
                    for (int c = bc; c < bc + boxSize; c++) {
                        char val = board[r][c];
                        if (val != '.' && !seen.add(val)) return false;
                    }
                }
            }
        }

        return true;
    }
}
