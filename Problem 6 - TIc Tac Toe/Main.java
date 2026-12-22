
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        int size;
        Scanner sc = new Scanner(System.in);
        size = sc.nextInt();

        TicTacToeGame game = TicTacToeFactory.createGame(GameType.STANDARD, size);
        IObserver ob = new ConsoleNotifier();
        game.addObserver(ob);

        Player p1 = new Player(1, "Kunal", new Symbol('x'));
        Player p2 = new Player(2,"Macchu",new Symbol('o'));

        game.addPlayer(p1);
        game.addPlayer(p2);

        game.play();

    }
}