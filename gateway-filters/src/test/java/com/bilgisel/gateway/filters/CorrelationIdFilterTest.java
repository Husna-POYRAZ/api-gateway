package com.bilgisel.gateway.filters;

import com.bilgisel.gateway.common.constants.GatewayConstants;
import org.junit.jupiter.api.Test;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CorrelationIdFilterTest {

    private final CorrelationIdFilter filter = new CorrelationIdFilter();

    @Test
    void filter_shouldAddCorrelationIdWhenMissing() {
        MockServerHttpRequest request = MockServerHttpRequest.get("/test").build();
        MockServerWebExchange exchange = MockServerWebExchange.from(request);

        GatewayFilterChain chain = mock(GatewayFilterChain.class);
        when(chain.filter(any())).thenAnswer(invocation -> {
            MockServerWebExchange mutatedExchange = invocation.getArgument(0);
            String correlationId = mutatedExchange.getRequest().getHeaders()
                    .getFirst(GatewayConstants.X_CORRELATION_ID_HEADER);
            assertThat(correlationId).isNotNull().isNotBlank();
            return Mono.empty();
        });

        StepVerifier.create(filter.filter(exchange, chain))
                .verifyComplete();
    }

    @Test
    void filter_shouldPreserveExistingCorrelationId() {
        String existingId = "existing-correlation-id";
        MockServerHttpRequest request = MockServerHttpRequest.get("/test")
                .header(GatewayConstants.X_CORRELATION_ID_HEADER, existingId)
                .build();
        MockServerWebExchange exchange = MockServerWebExchange.from(request);

        GatewayFilterChain chain = mock(GatewayFilterChain.class);
        when(chain.filter(any())).thenAnswer(invocation -> {
            MockServerWebExchange mutatedExchange = invocation.getArgument(0);
            String correlationId = mutatedExchange.getRequest().getHeaders()
                    .getFirst(GatewayConstants.X_CORRELATION_ID_HEADER);
            assertThat(correlationId).isEqualTo(existingId);
            return Mono.empty();
        });

        StepVerifier.create(filter.filter(exchange, chain))
                .verifyComplete();
    }
}
