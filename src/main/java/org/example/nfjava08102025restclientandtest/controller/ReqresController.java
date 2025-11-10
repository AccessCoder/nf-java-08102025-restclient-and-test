package org.example.nfjava08102025restclientandtest.controller;


import com.fasterxml.jackson.core.JsonProcessingException;
import org.example.nfjava08102025restclientandtest.model.NewReqUser;
import org.example.nfjava08102025restclientandtest.model.ReqUser;
import org.example.nfjava08102025restclientandtest.model.dto.NewReqUserDto;
import org.example.nfjava08102025restclientandtest.service.ReqresService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class ReqresController {

    private final ReqresService reqresService;


    public ReqresController(ReqresService reqresService) {
        this.reqresService = reqresService;
    }

    @GetMapping
    public List<ReqUser> getAllUsers(){
        return reqresService.getAllUsers();
    }

    @PostMapping
    public NewReqUser saveUser(@RequestBody NewReqUserDto reqUser) throws JsonProcessingException {
        return reqresService.saveUser(reqUser);
    }
}
