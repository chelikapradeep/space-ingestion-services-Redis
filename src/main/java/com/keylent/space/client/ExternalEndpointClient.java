package com.keylent.space.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;

import java.time.Duration;

@Component
public class ExternalEndpointClient {

    private final WebClient webClient;

    public ExternalEndpointClient() {
        this.webClient = WebClient.builder()
                .clientConnector(
                        new ReactorClientHttpConnector(
                                HttpClient.create()
                                        .responseTimeout(Duration.ofSeconds(2))
                        )
                )
                .build();
    }

    public void call(String url) {
        webClient.get()
                .uri(url)
                .retrieve()
                .toBodilessEntity()
                .doOnSuccess(res ->
                        System.out.println("External call -> " + url +
                                " | Status: " + res.getStatusCode()))
                .doOnError(err ->
                        System.err.println("External call failed -> " + err.getMessage()))
                .subscribe();
    }
}
