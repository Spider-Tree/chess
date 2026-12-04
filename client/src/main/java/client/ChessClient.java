package client;
import java.util.Scanner;
import java.util.Arrays;

import exception.ResponseException;

import server.ServerFacade;

import static ui.EscapeSequences.*;
public class ChessClient {
    private String username=null;
    private final ServerFacade server;
    private State state = State.SIGNEDOUT;
     public ChessClient(String serverURL) throws ResponseException {
        server = new ServerFacade(serverURL);

    }

    public void run() {
        System.out.println(SET_TEXT_COLOR_BLACK+"Welcome to the chess game. Sign in to start");
        System.out.print(SET_TEXT_COLOR_DARK_GREY+help());

        Scanner scanner = new Scanner(System.in);
        var result = "";
        while (!result.equals("quit")){
            printPrompt();
            String line = scanner.nextLine();

            try {
                result = eval(line);
                System.out.print(SET_TEXT_COLOR_BLUE+result);
            } catch (Throwable ex){
                var msg = ex.toString();
                System.out.print(msg);
            }
        }
        System.out.println();
    }
    private void printPrompt(){
        System.out.print("\n"+ RESET_TEXT_COLOR+">>> "+SET_TEXT_COLOR_GREEN);
    }

    public String eval(String input){
        try{
            String[] tokens = input.toLowerCase().split(" ");
            String cmd = (tokens.length>0) ? tokens[0] : "help";
            String[] params = Arrays.copyOfRange(tokens, 1, tokens.length);
            return switch (cmd){
                case "register" -> register(params);
                case "login" -> logIn(params);
                case "create" -> createGame(params);
                case "join" -> joinGame(params);
                case "logout" -> logOut();
                case "observe" -> observeGame(params);
                case "list" -> listGames(params);
                case "quit" -> "quit";
                default -> help();
            };
        } catch (ResponseException ex){
            return ex.getMessage();
        }
    }

    public String logIn(String... params) throws ResponseException{
        if (params.length == 2){
            try {

                server.logIn(params[0],params[1]);
            }
           catch (ResponseException ex){
                if (ex.getCode() == ResponseException.Code.UNAUTHORIZED_ERROR){
                    throw new ResponseException(ResponseException.Code.CLIENT_ERROR, "Error: Password or Username Invalid" );
                }
           }
        }
        throw new ResponseException(ResponseException.Code.CLIENT_ERROR,"Expected: <USERNAME> <PASSWORD>");
    }
    public String register(String... params) throws ResponseException{
        if (params.length ==3){
            try {
                server.register(params[0], params[1], params[2]);

            }
            catch (ResponseException ex){
                if (ex.getCode() == ResponseException.Code.CLIENT_ERROR){
                    throw new ResponseException(ResponseException.Code.CLIENT_ERROR, "Error: Username Already Taken" );
                }
            }
        }
        throw new ResponseException(ResponseException.Code.CLIENT_ERROR,"Expected: <USERNAME> <PASSWORD> <EMAIL>");
    }
    public String createGame(String... params) throws ResponseException{
        assertLogIn();
         if (params.length==1){
            try {
                server.createGame(params[0]);
            }
            catch (ResponseException ex){
                if (ex.getCode() == ResponseException.Code.ALREADY_TAKEN_ERROR){
                    throw new ResponseException(ResponseException.Code.CLIENT_ERROR, "Expected: <NAME>" );
                }
            }
        }
        throw new ResponseException(ResponseException.Code.CLIENT_ERROR,"Expected: <NAME>");
    }
    public String joinGame(String... params) throws ResponseException{
        assertLogIn();
         if (params.length==2){
            try {
                String gameID=params[0];
                String color = params[1];
                if (color.equals("WHITE")||color.equals("BLACK")){
                    server.joinGame(gameID,color);
                }
                throw new ResponseException(ResponseException.Code.CLIENT_ERROR,"Error: Invalid Color");
            }
            catch (ResponseException ex){
                if (ex.getCode()== ResponseException.Code.ALREADY_TAKEN_ERROR){
                    throw new ResponseException(ResponseException.Code.CLIENT_ERROR,"Chosen color is taken");
                }
                else if (ex.getCode()== ResponseException.Code.CLIENT_ERROR){
                    throw new ResponseException(ResponseException.Code.CLIENT_ERROR,"Expected: <ID> [WHITE|BLACK]");
                }
            }
        }
        throw new ResponseException(ResponseException.Code.CLIENT_ERROR,"Expected: <ID> [WHITE|BLACK]");
    }
    public String logOut() throws ResponseException{
         assertLogIn();
       try{
           server.logOut();
       }
       catch (ResponseException ex){
           throw new ResponseException(ResponseException.Code.SERVER_ERROR,"Logout Unsuccesful");
       }
       return "placeholder";
    }
    public String observeGame(String... params) throws ResponseException{
        return null;
    }
    public String listGames(String... params) throws ResponseException{
         assertLogIn();
         try {server.listGames();}
         catch (ResponseException ex){
             throw new ResponseException(ResponseException.Code.SERVER_ERROR,"List Unsuccesful");
         }
         return "placeholder";
    }

    public String help(){
        if (state==State.SIGNEDOUT){
            return """
                    - register <USERNAME> <PASSWORD> <EMAIL> - to create an account
                    - login <USERNAME> <PASSWORD> - to play chess
                    - quit
                    - help - lists possible commands
                    """;
        }
        else{
            return """
                    - create <NAME> - create a game
                    - join <ID> [WHITE|BLACK] - join a game
                    - observe <ID> - watch a game
                    - list - lists all games
                    - logout
                    - quit
                    - help - lists possible commands
                    """;
        }

    }

    private void assertLogIn() throws ResponseException{
        if (state == State.SIGNEDOUT){
            throw new ResponseException(ResponseException.Code.UNAUTHORIZED_ERROR,"You must sign in ");
        }
    }
}
