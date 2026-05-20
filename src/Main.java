import models.Game;
import models.Player;

void main() {
    Scanner sc = new Scanner(System.in);
    List<Player> players = new ArrayList<>();

    int numPlayers = sc.nextInt();
    for (int i = 0; i < numPlayers; i++) {
        String name = sc.nextLine();
        char symbol = (char) sc.nextByte();
        players.add(new Player(name,symbol));
    }
    Game game = new Game(players);
    game.start();
}
