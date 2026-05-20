package models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Game {
    Integer boardDimensions;
    Integer numMoves = 0;
    List<Player> players;
    Board board;
    GameStatus gameStatus;
    List<HashMap<Player,Integer>> rowMap;
    List<HashMap<Player,Integer>> colMap;
    HashMap<Player,Integer> diagonalMap;
    HashMap<Player,Integer> antiDiagonalMap;


    public Game(List<Player> players) {
        this.players = players;
        boardDimensions = players.size()+1;
        board = new Board(boardDimensions);
        rowMap = new ArrayList<>();
        colMap = new ArrayList<>();
        diagonalMap = new HashMap<>();
        antiDiagonalMap = new HashMap<>();

        for(int i = 0; i < boardDimensions; i++) {
            rowMap.add(new HashMap<>());
            colMap.add(new HashMap<>());
        }
    }

    public GameStatus checkWinner(Move move) {
        int row = move.row;
        int col = move.col;
        numMoves++;

        rowMap.get(row).put(move.player, rowMap.get(row).getOrDefault(move.player,0)+1);
        colMap.get(col).put(move.player, colMap.get(col).getOrDefault(move.player,0)+1);
        if(rowMap.get(row).get(move.player).equals(boardDimensions) || colMap.get(col).get(move.player).equals(boardDimensions)) {
            return GameStatus.WINNER;
        }

        if(row + col == boardDimensions){
            antiDiagonalMap.put(move.player, antiDiagonalMap.get(move.player)+1);
            if(antiDiagonalMap.get(move.player).equals(boardDimensions))    return GameStatus.WINNER;
        }

        if(row == col) {
            diagonalMap.put(move.player, diagonalMap.get(move.player)+1);
            if(diagonalMap.get(move.player).equals(boardDimensions))    return GameStatus.WINNER;
        }

        return numMoves < boardDimensions*boardDimensions ? GameStatus.IN_PROGRESS: GameStatus.DRAW;
    }

    public Player start() {
        int currentTurn = 0, currentPlayer = 0;

        while(gameStatus.equals(GameStatus.IN_PROGRESS)){
            currentTurn++;
            currentPlayer = currentTurn % players.size();
            Player player = players.get(currentPlayer);
            Move move = player.makeMove();
            gameStatus = checkWinner(move);
        }
        return gameStatus == GameStatus.WINNER ? players.get(currentPlayer): null;
    }
}
