package client;

import chess.ChessBoard;
import chess.ChessGame;
import chess.ChessPiece;
import chess.ChessPosition;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;


import static ui.EscapeSequences.*;
import static ui.EscapeSequences.BLACK_KNIGHT;

public class ChessBoardRender {
    private static final int BOARD_SIZE_IN_SQUARES=8;
    private static final int SQUARE_SIZE_IN_PADDED_CHARS=2;
    private static final int LINE_WIDTH_IN_PADDED_CHARS=1;
    public void renderChessBoard(ChessBoard board, ChessGame.TeamColor color){
        var out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        out.print(ERASE_SCREEN);
        drawHeaders(out,color);
        drawBoard(out,color, board);
        drawHeaders(out,color);

    }
    private static void drawHeaders(PrintStream out, ChessGame.TeamColor color){

        setDarkGray(out);
        String[] horinzontalHeaders={" a "," b "," c "," d "," e "," f "," g "," h "};

        drawHeader(out,EMPTY);
        for (int boardCol = 0; boardCol< BOARD_SIZE_IN_SQUARES; ++boardCol){
            if (ChessGame.TeamColor.WHITE==color){
                drawHeader(out,horinzontalHeaders[boardCol]);
            }
            else{
                drawHeader(out,horinzontalHeaders[horinzontalHeaders.length - boardCol - 1]);
            }

            if (boardCol < BOARD_SIZE_IN_SQUARES -1){
                out.print(EMPTY.repeat(LINE_WIDTH_IN_PADDED_CHARS));
            }
        }
        drawHeader(out,EMPTY);
        //setDarkGray(out);
        out.print(RESET_BG_COLOR);
        out.println();
    }
    private void drawBoard(PrintStream out,ChessGame.TeamColor color, ChessBoard board){
        String[] verticalHeaders={" 1 "," 2 "," 3 "," 4 "," 5 "," 6 "," 7 "," 8 "};
        for (int boardRow = 0; boardRow < BOARD_SIZE_IN_SQUARES; ++boardRow){
            if (color== ChessGame.TeamColor.WHITE)
            {
                drawHeader(out,verticalHeaders[boardRow]);
            }
            else {
                drawHeader(out,verticalHeaders[verticalHeaders.length-boardRow-1]);
            }

            drawRow(out, color, board, boardRow);

            if (color== ChessGame.TeamColor.WHITE)
            {
                drawHeader(out,verticalHeaders[boardRow]);
            }
            else {
                drawHeader(out,verticalHeaders[verticalHeaders.length-boardRow-1]);
            }
            out.print(RESET_BG_COLOR);
            out.println();

        }
    }
    private void drawRow(PrintStream out, ChessGame.TeamColor color, ChessBoard board, int boardRow){
        for (int squareRow = 0; squareRow < SQUARE_SIZE_IN_PADDED_CHARS; ++squareRow){
            for (int boardCol = 0; boardCol < BOARD_SIZE_IN_SQUARES; ++boardCol){
                if (squareRow == SQUARE_SIZE_IN_PADDED_CHARS /2){
                    int prefixLength = SQUARE_SIZE_IN_PADDED_CHARS/2;
                    int suffixLength = SQUARE_SIZE_IN_PADDED_CHARS - prefixLength - 1;

                    out.print(EMPTY.repeat(prefixLength));
                    printSquare(out,board, new ChessPosition(boardRow+1,boardCol+1));
                    out.print(EMPTY.repeat(suffixLength));
                }
            }
        }
    }
    private void printSquare(PrintStream out, ChessBoard board, ChessPosition position) {
        if ((position.getRow() + position.getColumn()) % 2 == 0) {
            out.print(SET_BG_COLOR_WHITE);
        } else {
            out.print(SET_BG_COLOR_BLACK);
        }

        if (board.getPiece(position) != null) {
            switch (board.getPiece(position).toString()) {
                case "B": {
                    out.print(SET_TEXT_COLOR_MAGENTA);
                    out.print(WHITE_BISHOP);
                    break;
                }
                case "K": {
                    out.print(SET_TEXT_COLOR_MAGENTA);
                    out.print(WHITE_KING);
                    break;
                }
                case "N": {
                    out.print(SET_TEXT_COLOR_MAGENTA);
                    out.print(WHITE_KNIGHT);
                    break;
                }
                case "Q": {
                    out.print(SET_TEXT_COLOR_MAGENTA);
                    out.print(WHITE_QUEEN);
                    break;
                }
                case "P": {
                    out.print(SET_TEXT_COLOR_MAGENTA);
                    out.print(WHITE_PAWN);
                    break;
                }
                case "R": {
                    out.print(SET_TEXT_COLOR_MAGENTA);
                    out.print(WHITE_ROOK);
                    break;
                }
                case "b": {
                    out.print(SET_TEXT_COLOR_RED);
                    out.print(BLACK_BISHOP);
                    break;
                }
                case "k": {
                    out.print(SET_TEXT_COLOR_RED);
                    out.print(BLACK_KING);
                    break;
                }
                case "n": {
                    out.print(SET_TEXT_COLOR_RED);
                    out.print(BLACK_KNIGHT);
                    break;
                }
                case "q": {
                    out.print(SET_TEXT_COLOR_RED);
                    out.print(BLACK_QUEEN);
                    break;
                }
                case "p": {
                    out.print(SET_TEXT_COLOR_RED);
                    out.print(BLACK_PAWN);
                    break;
                }
                case "r": {
                    out.print(SET_TEXT_COLOR_RED);
                    out.print(BLACK_ROOK);
                    break;
                }
                default: {
                    out.print(EMPTY);
                    break;
                }
            }
        } else {
            out.print(EMPTY);
        }

    }
    private static void drawHeader(PrintStream out, String headerText){
        int prefixLength = SQUARE_SIZE_IN_PADDED_CHARS/2;
        int suffixLength = SQUARE_SIZE_IN_PADDED_CHARS - prefixLength - 1;

        out.print(EMPTY.repeat(prefixLength));
        printHeaderText(out,headerText);
        out.print(EMPTY.repeat(suffixLength));

    }
    private static void printHeaderText(PrintStream out, String headerText){
        out.print(SET_BG_COLOR_DARK_GREY);
        out.print(SET_TEXT_BOLD);
        out.print(SET_TEXT_COLOR_BLACK);
        out.print(headerText);

        setDarkGray(out);
    }

    private static void setBlack(PrintStream out){
        out.print(SET_BG_COLOR_BLACK);
        out.print(SET_TEXT_COLOR_BLACK);
    }
    private static void setDarkGray(PrintStream out){
        out.print(SET_BG_COLOR_DARK_GREY);
        out.print(SET_BG_COLOR_DARK_GREY);
    }
    private static void setWhite(PrintStream out){
        out.print(SET_BG_COLOR_WHITE);
        out.print(SET_TEXT_COLOR_WHITE);
    }

}
