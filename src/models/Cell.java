package models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Cell {
    Player player;
    CellState state =  CellState.EMPTY;
}
