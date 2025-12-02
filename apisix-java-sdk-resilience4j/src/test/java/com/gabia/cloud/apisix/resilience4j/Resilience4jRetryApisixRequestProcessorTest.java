package com.gabia.cloud.apisix.resilience4j;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
final class Resilience4jRetryApisixRequestProcessorTest {

    private final ObjectMapper mapper = new ObjectMapper();
    private final HttpRequest request =
            HttpRequest.newBuilder(URI.create("http://localhost/test")).build();

    @Mock
    private HttpClient client;

    @Test
    @DisplayName("RuntimeException 발생 시 최대 시도 내에서 성공할 때까지 재시도 수행")
    void retriesRuntimeExceptionsUntilSuccess() throws Exception {
        var attempts = new AtomicInteger();
        var response = mock(HttpResponse.class);

        doAnswer(invocation -> {
                    var attempt = attempts.incrementAndGet();
                    if (attempt < 3) {
                        throw new RuntimeException();
                    }
                    return response;
                })
                .when(client)
                .send(eq(request), any(HttpResponse.BodyHandler.class));

        var processor = Resilience4jRetryApisixRequestProcessor.of(
                builder -> builder.maxAttempts(3).waitDuration(Duration.ofMillis(1)), () -> client);

        var result = processor.apply(mapper, request);

        assertEquals(response, result);
        assertEquals(3, attempts.get());
        verify(client, times(3)).send(eq(request), any(HttpResponse.BodyHandler.class));
        verify(client, times(3)).close();
    }

    @Test
    @DisplayName("IOException 발생 시 최대 시도 내에서 성공할 때까지 재시도 수행")
    void wrapsIoExceptionAndStopsAfterMaxAttempts() throws Exception {
        var attempts = new AtomicInteger();
        var ioException = new IOException();

        doAnswer(invocation -> {
                    attempts.incrementAndGet();
                    throw ioException;
                })
                .when(client)
                .send(eq(request), any(HttpResponse.BodyHandler.class));

        var processor = Resilience4jRetryApisixRequestProcessor.of(
                builder -> builder.maxAttempts(2).waitDuration(Duration.ofMillis(1)), () -> client);

        var exception = assertThrows(UncheckedIOException.class, () -> processor.apply(mapper, request));

        assertEquals(ioException, exception.getCause());
        assertEquals(2, attempts.get());
        verify(client, times(2)).send(eq(request), any(HttpResponse.BodyHandler.class));
        verify(client, times(2)).close();
    }

    @Test
    @DisplayName("InterruptedException 발생 시 재시도를 수행하지 않음")
    void ignoresInterruptedExceptions() throws Exception {
        var attempts = new AtomicInteger();
        var interrupted = new InterruptedException();

        doAnswer(invocation -> {
                    attempts.incrementAndGet();
                    throw interrupted;
                })
                .when(client)
                .send(eq(request), any(HttpResponse.BodyHandler.class));

        var processor = Resilience4jRetryApisixRequestProcessor.of(
                builder -> builder.maxAttempts(5).waitDuration(Duration.ofMillis(1)), () -> client);

        var exception = assertThrows(HttpClientInterruptedException.class, () -> processor.apply(mapper, request));

        assertEquals(interrupted, exception.getCause());
        assertEquals(1, attempts.get());
        verify(client).send(eq(request), any(HttpResponse.BodyHandler.class));
        verify(client).close();
    }
}
