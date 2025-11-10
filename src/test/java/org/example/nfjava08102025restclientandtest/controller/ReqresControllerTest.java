package org.example.nfjava08102025restclientandtest.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.client.AutoConfigureMockRestServiceServer;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureMockRestServiceServer
class ReqresControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MockRestServiceServer mockRestServiceServer;

    @Test
    void getAllUsers() throws Exception {
        //GIVEN
        mockRestServiceServer
                .expect(requestTo("https://reqres.in/api/users"))
                .andRespond(withSuccess("""
                        {
                            "data": [
                                {
                                    "id": 1,
                                    "email": "george.bluth@reqres.in",
                                    "first_name": "George",
                                    "last_name": "Bluth",
                                    "avatar": "https://reqres.in/img/faces/1-image.jpg"
                                }
                                ]
                        }
                        """, MediaType.APPLICATION_JSON));
        //WHEN & THEN
        mockMvc.perform(MockMvcRequestBuilders.get("/api/user"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json("""
                              [
                                {
                                    "id": 1,
                                    "email": "george.bluth@reqres.in",
                                    "first_name": "George",
                                    "last_name": "Bluth",
                                    "avatar": "https://reqres.in/img/faces/1-image.jpg"
                                }
                              ]
"""));


    }

    @Test
    void saveUser() throws Exception {
        mockRestServiceServer
                .expect(requestTo("https://reqres.in/api/users"))
                .andRespond(withSuccess("""
                        {
                             "name": "morpheus",
                             "job": "leader",
                             "id": "757",
                             "createdAt": "2025-11-07T15:56:45.723Z"
                         }
                        """, MediaType.APPLICATION_JSON));
        //WHEN & THEN
        mockMvc.perform(MockMvcRequestBuilders.post("/api/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""

                            {
                             "name": "morpheus",
                             "job": "leader"
                            }
                                                    """))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json("""
                         {
                             "name": "morpheus",
                             "job": "leader",
                             "id": "757",
                             "createdAt": "2025-11-07T15:56:45.723Z"
                         }
"""));

    }
}