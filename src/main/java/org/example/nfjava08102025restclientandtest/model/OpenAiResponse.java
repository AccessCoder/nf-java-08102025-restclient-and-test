package org.example.nfjava08102025restclientandtest.model;

import java.util.List;

public record OpenAiResponse(List<OpenAIChoice> choices) {

    public String getResponse() {
        return choices.getFirst().message().content();
    }
}
