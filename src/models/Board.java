package models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Board {
    Integer dimensions;
    Integer numMoves = 0;
    List<List<Cell>>  board;

    public Board(Integer dimensions) {
        this.dimensions = dimensions;
        this.board = new ArrayList<>();
        for (int i = 0; i < dimensions; i++) {


            board.add(new ArrayList<>());
            for(int j = 0; j < dimensions; j++){
                board.get(i).add(new Cell());
            }
        }
    }
}
