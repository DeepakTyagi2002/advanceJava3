public class fourQueen {

    static char[][] board = new char[4][4];

    public static void main(String[] args) {

      
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                board[i][j] = '.';
            }
        }

        placeQueen(0);
    }

    static void placeQueen(int r) {

        if (r == 4) {
            printBoard();
            System.out.println();
            return;
        }

        for (int c = 0; c < 4; c++) {
            if (isSafe(r, c)) {
                board[r][c] = 'Q';
                placeQueen(r + 1);
                board[r][c] = '.';   
            }
        }
    }

    static boolean isSafe(int r, int c) {
        for (int i = 0; i < r; i++) {
            if (board[i][c] == 'Q')
                return false;
        }

        for (int i = r - 1, j = c - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q')
                return false;
        }
        for (int i = r - 1, j = c + 1; i >= 0 && j < 4; i--, j++) {
            if (board[i][j] == 'Q')
                return false;
        }

        return true;
    }

    static void printBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}

