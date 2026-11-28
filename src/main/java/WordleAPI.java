import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;

//Connects to the nytimes Wordle API to retrieve the answer for the day
//@Author Jazmine McGowan

public class WordleAPI {
    private final HttpClient client;
    private final ObjectMapper map;

    public WordleAPI() {
        client = HttpClient.newHttpClient();
        map = new ObjectMapper();
    }

    //Retrieves the Wordle answer from the nytimes API
    //Throws an IOException if the request fails or response/getSolution is invalid
    //Throws an InterruptedExceptionif the request is interrupted while waiting for the response
    public String getWordleOfTheDay() throws IOException, InterruptedException {
        LocalDate today = LocalDate.now();
        String date = today.toString();
        String apiURL = "https://www.nytimes.com/svc/wordle/v2/" + date + ".json";

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(apiURL)).timeout(Duration.ofSeconds(30)).header("User-Agent", "Mozilla/5.0").GET().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Failed to retrieve Word of the Day");
        }

        JsonNode jsonResponse = map.readTree(response.body());
        JsonNode getSolution = jsonResponse.get("solution");

        if (getSolution == null || !getSolution.isTextual()) {
            throw new IOException("Word of the Day was not found.");
        }

        return getSolution.asText().toUpperCase();
    }
}
