package com.fintech.transactions.infrastructure;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class TransactionClient {
    private final WebClient webClient;

    public TransactionClient(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:8080/api/transactions").build();
    }

    public String getTransactions() {
        return webClient.get()
               .retrieve()
               .bodyToMono(String.class)
               .block();
    }
}