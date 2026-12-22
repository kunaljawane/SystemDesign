public interface IRules{
    public boolean isValidMove(Board b,int row, int col);
    public boolean isWin(Board b,Symbol s);
    public boolean isDraw(Board b);
}
