package org.example.nfjava08102025restclientandtest.service;

import org.example.nfjava08102025restclientandtest.model.OpenAiRequest;
import org.example.nfjava08102025restclientandtest.model.OpenAiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OpenAIService {

    private final ClientService client;
    private final String key;


    public OpenAIService(ClientService client, @Value("${OPEN_AI_KEY}") String key) {
        this.client = client;
        this.key = key;
    }



    public String getType(String ing) {
        OpenAiRequest request =
                new OpenAiRequest("Bitte antworte mir nur mit regular, vegan oder vegetarisch. Welcher Typ passt auf folgende Zutat: " + ing);
        return client.getClient()
                .post()
                .uri("https://api.openai.com/v1/chat/completions")
                .header("Authorization", key)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(OpenAiResponse.class)
                .getResponse();
    }


}
