package models;

import lombok.AllArgsConstructor;

import java.util.Scanner;

@AllArgsConstructor
public class Player {
    String name;
    Character symbol;

    public Move makeMove(){
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();
        return new Move(row,col,this);
    }
}
