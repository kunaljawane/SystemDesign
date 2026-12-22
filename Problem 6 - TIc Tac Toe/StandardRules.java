
public class StandardRules implements IRules {

    @Override
    public boolean isValidMove(Board b, int row, int col) {
        return b.isCellEmpty(row, col);
    }

    @Override
    public boolean isWin(Board b, Symbol s) {
        int size = b.getSize();

        //check row 
        for (int i = 0; i < size; i++) {
            boolean win = true;
            for (int j = 0; j < size; j++) {
                if (b.getCell(i, j) != s) {
                    win = false;
                    break;
                }
            }
            if (win) {
                return true;
            }
        }
        //check column
        for (int j = 0; j < size; j++) {
            boolean win = true;
            for (int i = 0; i < size; i++) {
                if (b.getCell(i, j) != s) {
                    win = false;
                    break;
                }
            }
            if (win) {
                return true;
            }
        }
        //check diagonal
        boolean win = true;

        for (int i = 0; i < size; i++) {
            if (b.getCell(i, i) != s) {
                win = false;
                break;
            }
        }

        if (win) {
            return true;
        }
        //check anti-diagonal
        win = true;
        for (int i = 0; i < size; i++) {
            if (b.getCell(i, size - i - 1) != s) {
                win = false;
                break;
            }
            if (win) {
                return true;
            }
        }

        return win;

    }

    @Override
    public boolean isDraw(Board b) {
        int size = b.getSize();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (b.getCell(i, j) == b.getEmptyCell()) {
                    return false;
                }
            }
        }
        return true;
    }

}
