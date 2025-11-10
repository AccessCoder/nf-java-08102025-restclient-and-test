package org.example.nfjava08102025restclientandtest.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ClientService {

    private final RestClient restClient;

    public ClientService(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.build();
    }

    public RestClient getClient(){
        return restClient;
    }
}
