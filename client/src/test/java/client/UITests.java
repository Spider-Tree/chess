package client;
import chess.ChessBoard;
import chess.ChessGame;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

 class UITests {
     private static ChessBoard board = new ChessBoard();
    private static ChessBoardRender render = new ChessBoardRender();
     @Test
     void headerRenders() {
         board.resetBoard();
         render.renderChessBoard(board, ChessGame.TeamColor.WHITE);
         //render.renderChessBoard(board, ChessGame.TeamColor.BLACK);
     }


}
