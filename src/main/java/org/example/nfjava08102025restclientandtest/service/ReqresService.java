package org.example.nfjava08102025restclientandtest.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.nfjava08102025restclientandtest.model.NewReqUser;
import org.example.nfjava08102025restclientandtest.model.ReqUser;
import org.example.nfjava08102025restclientandtest.model.ReqresResponse;
import org.example.nfjava08102025restclientandtest.model.dto.NewReqUserDto;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class ReqresService {

    private final ClientService client;


    public ReqresService(ClientService client ) {
        this.client = client;
    }

//    public ReqresService(RestClient.Builder restClientbuilder) {
//        this.restClient = restClientbuilder
//                .baseUrl("https://reqres.in/api/users")
//                .defaultHeader("x-api-key", "reqres-free-v1")
//                .build();
//    }

    public List<ReqUser> getAllUsers() {
        return client.getClient()
                .get()
                .uri("https://reqres.in/api/users")
                .header("x-api-key", "reqres-free-v1")
                .retrieve()
                .body(ReqresResponse.class)
                .data();
    }

    public NewReqUser saveUser(NewReqUserDto reqUser) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(reqUser);
        return client.getClient()
                .post()
                .uri("https://reqres.in/api/users")
                .header("x-api-key", "reqres-free-v1")
                .contentType(MediaType.APPLICATION_JSON)
                .body(reqUser)
                .retrieve()
                .body(NewReqUser.class);
    }
}
