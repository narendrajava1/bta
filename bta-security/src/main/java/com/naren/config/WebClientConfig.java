package com.naren.config;

import org.slf4j.MDC;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient(WebClient.Builder builder) {
        return builder
                .filter(addTraceIdFilter())  // ✅ attach traceId to every request
                .build();
    }

    private ExchangeFilterFunction addTraceIdFilter() {
        return (request, next) -> {
            String traceId = MDC.get("traceId");  // Get from MDC (already set by interceptor)
            if (traceId != null) {
                request = ClientRequest.from(request)
                        .header("X-Trace-Id", traceId)
                        .build();
            }
            return next.exchange(request);
        };
    }
}
