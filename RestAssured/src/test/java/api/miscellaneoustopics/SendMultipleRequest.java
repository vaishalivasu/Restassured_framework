package api.miscellaneoustopics;

import java.net.http.*;
import java.net.URI;
import java.util.List;
import java.util.concurrent.*;

import java.net.http.*;
import java.net.URI;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class SendMultipleRequest {
    public static void main(String[] args) {
        // Create HttpClient instance
        HttpClient client = HttpClient.newHttpClient();

        // List of URLs to fetch
        List<String> urls = List.of(
            "https://api.example.com/data1",
            "https://api.example.com/data2",
            "https://api.example.com/data3"
        );

        // List of CompletableFutures to handle multiple requests
        List<CompletableFuture<String>> futures = urls.stream()
            .map(url -> fetchAsync(client, url))
            .collect(Collectors.toList());

        // Combine all futures and wait for them to complete
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        // Process responses
        futures.forEach(future -> future.thenAccept(response -> System.out.println("Response: " + response)));
    }

    // Asynchronous method to fetch API response
    private static CompletableFuture<String> fetchAsync(HttpClient client, String url) {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .build();

        return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
            .thenApply(HttpResponse::body);
    }
}
