package org.example.nfjava08102025restclientandtest.controller;

import org.example.nfjava08102025restclientandtest.service.OpenAIService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/open")
public class OpenAiController {

    private final OpenAIService openAIService;

    public OpenAiController(OpenAIService openAIService) {
        this.openAIService = openAIService;
    }

    @GetMapping
    public String getType(@RequestParam String ing) {
        return openAIService.getType(ing);
    }
}
