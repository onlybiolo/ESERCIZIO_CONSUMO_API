package Classi;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API {
    private final String url = "https://pokeapi.co/api/v2";
    private HttpClient httpClient;

    public API()
    {
        httpClient = HttpClient.newHttpClient();
    }

    public Pokemon getPokemonByName(String nome) throws IOException, InterruptedException {
        HttpRequest req = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(url + "/pokemon/" + nome))
                .build();

        HttpResponse<String> res = httpClient.send(req, HttpResponse.BodyHandlers.ofString());
        if ( res.statusCode() != 200 )
        {
            throw new IOException("Errore. Status: " + res.statusCode());
        }

        Gson gson = new Gson();
        return gson.fromJson(res.body(), Pokemon.class);
    }
}
