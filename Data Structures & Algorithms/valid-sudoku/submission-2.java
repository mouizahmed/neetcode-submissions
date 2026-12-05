class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer, Set<Character>> rows = new HashMap<>();
        HashMap<Integer, Set<Character>> cols = new HashMap<>();
        HashMap<String, Set<Character>> squares = new HashMap<>();

        for (int r = 0; r < board.length; r++) {
            if (rows.get(r) == null) rows.put(r, new HashSet<>());
            rows.computeIfAbsent(r, k -> new HashSet<>());

            for (int c = 0; c < board[0].length; c++) {
                cols.computeIfAbsent(c, k -> new HashSet<>());
                String squareKey = (r / 3) + "," + (c / 3);
                squares.computeIfAbsent(squareKey, k -> new HashSet<>());

                char val = board[r][c];
                if (val == '.') continue;

                if (rows.get(r).contains(val) || cols.get(c).contains(val) || squares.get(squareKey).contains(val)) return false;

                rows.get(r).add(val);
                cols.get(c).add(val);
                squares.get(squareKey).add(val);


            }

            
        }
        
        return true;
    }
}
