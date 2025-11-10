package org.example.nfjava08102025restclientandtest.model;

import java.util.Collections;
import java.util.List;

public record OpenAiRequest(String model,
                            List<OpenAIMessage> messages) {
    public OpenAiRequest(String message) {
        this("gpt-4o-mini", List.of(new OpenAIMessage("user", message)));
    }
}
