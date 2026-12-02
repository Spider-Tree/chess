package  server;

import com.google.gson.Gson;
import exception.ResponseException;
import model.*;
import java.net.http.HttpClient;
import java.net.*;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;

public class ServerFacade {
    private final HttpClient client = HttpClient.newHttpClient();
    private final String serverUrl;

    public ServerFacade(String url){
        serverUrl = url;
    }

    public AuthData logIn(String username,String password) throws ResponseException {
    var request = buildRequest("POST", "/session",username+" "+password);
    var response = sendRequest(request);
    //not correct yet
    return handleResponse(response,AuthData.class);
    }

    public AuthData register(String username, String password, String email) throws ResponseException{
        var request = buildRequest("POST", "/user", username+" "+password+" "+email);
        var response = sendRequest(request);
        return handleResponse(response, AuthData.class);
    }

    public void logOut(String authToken) throws ResponseException{
        var request = buildRequest("DELETE", "/session", authToken);
        var response = sendRequest(request);
         handleResponse(response,null);
    }

    public int createGame( String gameName) throws ResponseException {
        var request = buildRequest("POST", "/game",gameName);
        var response = sendRequest(request);
        return handleResponse(response,int.class);
    }
    public void listGames() throws ResponseException{
        //come back to as it need more work
    }
    public void joinGame(String playerColor, String gameID) throws ResponseException{
        var request = buildRequest("PUT", "/game", playerColor+" "+ gameID);
        var response = sendRequest(request);
        handleResponse(response,null);
    }

    public void observeGame(String gameID) throws ResponseException{
        //have no idea what to do for this.
    }

    private HttpRequest buildRequest(String method, String path, Object body){
        var request = HttpRequest.newBuilder()
                .uri(URI.create(serverUrl + path))
                .method(method, makeRequestBody(body));
        if (body != null) {
            request.setHeader("Content-Type", "application/json");
        }
        return request.build();
    }

    private BodyPublisher makeRequestBody(Object request){
        if (request !=null){
            return BodyPublishers.ofString(new Gson().toJson(request));
        } else {
            return BodyPublishers.noBody();
        }
    }

    private HttpResponse<String> sendRequest(HttpRequest request) throws ResponseException {
        try {
            return client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception ex){
            throw new ResponseException(ResponseException.Code.SERVER_ERROR,ex.getMessage());
        }
    }

    private <T> T handleResponse(HttpResponse<String> response, Class<T> responseClass) throws ResponseException{
        var status = response.statusCode();
        if (!isSuccessful(status)){
            var body = response.body();
            if (body != null){
                throw ResponseException.fromJson(body);
            }
            throw new ResponseException(ResponseException.fromHttpStatusCode(status),"other failure" +status);
        }

        if (responseClass != null){
            return new Gson().fromJson(response.body(), responseClass);
        }
        return null;
    }
    private boolean isSuccessful(int status){
        return status / 100 ==2;
    }
}
