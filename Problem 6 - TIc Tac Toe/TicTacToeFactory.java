public class TicTacToeFactory{

    public static TicTacToeGame createGame(GameType gt,int boardSize){
        TicTacToeGame game = new TicTacToeGame(boardSize);
        if(gt==GameType.STANDARD){
            game.setRule(new StandardRules());
            return game;
        }
        return null;
    }
    
}