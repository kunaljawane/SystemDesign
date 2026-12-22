
import java.util.*;

public class TicTacToeGame {

    public Board b;
    public IRules rules;
    Deque<Player> players;
    ArrayList<IObserver> obList;
    boolean gameOver;

    public TicTacToeGame(int boardSize) {
        b = new Board(boardSize);
        players = new ArrayDeque<>();
        obList = new ArrayList<>();
        gameOver = false;
    }

    public void addPlayer(Player p) {
        players.add(p);
    }

    public void addObserver(IObserver obs) {
        obList.add(obs);
    }

    public void notify(String msg) {
        for (IObserver obs : obList) {
            obs.update(msg);
        }
    }

    public void setRule(IRules rule) {
        this.rules = rule;
    }

    public void play() {
        if (players.size() < 2) {
            System.out.println("Atleast 2 Players required");
            return;
        }
        while (!gameOver) {
            b.display();

            //get current player and move
            Player currPlayer = players.getFirst();
            System.out.println(currPlayer.getName() + " : " + currPlayer.getS() + " Enter your move:");
            int row;
            int col;
            Scanner sc = new Scanner(System.in);
            row = sc.nextInt();
            col = sc.nextInt();

            //check valid move
            if (rules.isValidMove(b, row, col)) {
                b.placeMark(row, col, currPlayer.getS());
                notify(currPlayer.getName() + " Played " + Integer.toString(row) + " " + Integer.toString(col));

                //check win
                if (rules.isWin(b, currPlayer.getS())) {
                    System.out.println(currPlayer.getName() + " Wins!!");
                    b.display();
                    notify(currPlayer.getName() + "wins...");
                    gameOver = true;
                } else if (rules.isDraw(b)) {
                    System.out.println("Game draw!!");
                    b.display();
                    notify("Game draw...");
                    gameOver = true;

                } else {
                    players.removeFirst();
                    players.addLast(currPlayer);
                }
            } else {
                System.out.println("Invalid Move..Try Again");
            }

        }

    }

}
