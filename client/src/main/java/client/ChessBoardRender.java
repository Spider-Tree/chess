package client;

import chess.ChessBoard;
import chess.ChessGame;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;


import static ui.EscapeSequences.*;

public class ChessBoardRender {
    private static final int BOARD_SIZE_IN_SQUARES=8;
    private static final int SQUARE_SIZE_IN_PADDED_CHARS=3;
    private static final int LINE_WIDTH_IN_PADDED_CHARS=1;
    public void renderChessBoard(ChessBoard board, ChessGame.TeamColor color){
        var out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        out.print(ERASE_SCREEN);
        drawHeaders(out,color);
        drawBoard(out);

    }
    private static void drawHeaders(PrintStream out, ChessGame.TeamColor color){
        setDarkGray(out);

        String[] horinzontalHeaders={" a "," b "," c "," d "," e "," f "," g "," h "};
        //String[] verticalHeaders={" 1 "," 2 "," 3 "," 4 "," 5 "," 6 "," 7 "," 8 "};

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
        out.print(RESET_BG_COLOR);
        out.println();
    }
    private void drawBoard(PrintStream out){}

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

}
