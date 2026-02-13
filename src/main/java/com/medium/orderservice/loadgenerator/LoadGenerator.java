package com.medium.orderservice.loadgenerator;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/simulate")
public class LoadGenerator {



        private final WebClient client =
                WebClient.builder()
                        .baseUrl("http://localhost:8080")
                        .build();

        // ---------- MVC LOAD TEST ----------

        @GetMapping("/mvc")
        public Mono<String> simulateMvc(
                @RequestParam(defaultValue = "100") int count) {

            long start = System.currentTimeMillis();

            return Flux.range(1, count)
                    .flatMap(i -> sendMvcOrder())
                    .then()
                    .map(v -> {
                        long time = System.currentTimeMillis() - start;
                        return "MVC completed " + count +
                                " orders in " + time + " ms";
                    });
        }

        // ---------- REACTIVE LOAD TEST ----------

        @GetMapping("/reactive")
        public Mono<String> simulateReactive(
                @RequestParam(defaultValue = "100") int count) {

            long start = System.currentTimeMillis();

            return Flux.range(1, count)
                    .flatMap(i -> sendReactiveOrder())
                    .then()
                    .map(v -> {
                        long time = System.currentTimeMillis() - start;
                        return "Reactive completed " + count +
                                " orders in " + time + " ms";
                    });
        }

        // ---------- Helpers ----------

        private Mono<String> sendMvcOrder() {
            return client.post()
                    .uri("/mvc/orders")
                    .bodyValue(sampleOrder())
                    .retrieve()
                    .bodyToMono(String.class);
        }

        private Mono<String> sendReactiveOrder() {
            return client.post()
                    .uri("/reactive/orders/withoutkafka")
                    .bodyValue(sampleOrder())
                    .retrieve()
                    .bodyToMono(String.class);
        }

        private Map<String, Object> sampleOrder() {
            return Map.of(
                    "productId", "SIM-PROD",
                    "quantity", 1,
                    "price", 99.99,
                    "customerId", "SIM"
            );
        }
    }


