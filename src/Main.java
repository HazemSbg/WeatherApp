import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String key = "2914032e89928e18cf04165559104bf3";        // API key
        Scanner scanner = new Scanner(System.in);               // Open the scanner
        System.out.println("Enter the city name: ");
        String city = scanner.nextLine();                       // City name
        scanner.close();                                        // Close the scanner

        try {
            // Create a Client
            HttpClient client = HttpClient.newHttpClient();
            // Create a request to the geo API to ge the lan and lon of a city
            HttpRequest geoRequest = HttpRequest.newBuilder()
                    .uri(new URI("https://api.openweathermap.org/geo/1.0/direct?q=" + city +"&limit=5&appid=" + key))
                    .GET()
                    .build();

            // Create a response
            HttpResponse<String> geoResponse = client.send(geoRequest, HttpResponse.BodyHandlers.ofString());

            // If the status code is not 200
            if (geoResponse.statusCode() != 200) {
                System.out.println("Failed to get city coordinates");
                return;
            }

            ObjectMapper objectMapper = new ObjectMapper();     // Create a mapper
            List<CityCoordinates> cities = objectMapper.readValue(geoResponse.body(), new TypeReference<List<CityCoordinates>>() {});  // Map the json into a list of a class

            // Creating a request to the weather api
            HttpRequest weatherRequest = HttpRequest.newBuilder()
                    .uri(new URI("https://api.openweathermap.org/data/2.5/weather?lat=" + cities.get(0).getLat() + "&lon=" + cities.get(0).getLon() + "&appid=" + key + "&units=metric"))
                    .GET()
                    .build();

            // Creating response for weather request
            HttpResponse<String> weatherResponse = client.send(weatherRequest, HttpResponse.BodyHandlers.ofString());

            // If the request failed
            if (weatherResponse.statusCode() != 200) {
                System.out.println("Failed to get weather data");
            }

            // Parsing the data
            Weather weather = objectMapper.readValue(weatherResponse.body(), Weather.class);

            System.out.println("The weather in " + cities.get(0).getName() + " :\n");
            System.out.println("The sky is: " + weather.getWeather()[0].getDescription());
            System.out.println("Temperature: " + weather.getMain().getTemp());
            System.out.println("Min temp:    " + weather.getMain().getTemp_min());
            System.out.println("Max temp:    " + weather.getMain().getTemp_max());


        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}