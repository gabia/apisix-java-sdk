package com.gabia.cloud.apisix.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.JacksonBodyPublisher;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Credential;
import com.gabia.cloud.apisix.model.CredentialRequest;
import com.gabia.cloud.apisix.model.UserNamed;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.net.URI;
import java.net.http.HttpRequest;
import java.util.stream.StreamSupport;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class CredentialApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/consumers/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ObjectMapper mapper;

    @NonNull private final ApiSixRequestExecutor executor;

    /**
     * <p>Finds all credentials for a specific consumer.</p>
     * @param consumer the consumer identifier (username) for which to find credentials
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link Credential} objects representing all credentials for the specified consumer.
     */
    @NonNull public Iterable<Credential> findAll(@NonNull UserNamed consumer) {

        return () -> StreamSupport.stream(
                        new ApisixResponseIterable(
                                        properties,
                                        executor,
                                        properties
                                                .getHost()
                                                .resolve(BASE_PATH.resolve(consumer.getUsername() + "/credentials")))
                                .spliterator(),
                        false)
                .map(node -> mapper.convertValue(node.get("value"), Credential.class))
                .iterator();
    }

    /**
     * <p>Finds a specific credential by its ID for a given consumer.</p>
     * @param consumer the consumer identifier (username) for which to find the credential
     * @param id the ID of the credential to find
     * @throws java.util.NoSuchElementException if the credential is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Credential} object representing the credential with the specified ID for the given consumer.
     */
    @NonNull public Credential findById(@NonNull UserNamed consumer, @NonNull String id) {

        var request = properties
                .newRequest(BASE_PATH.resolve(consumer.getUsername() + "/credentials/" + id))
                .GET()
                .build();

        var response = executor.process(request);

        var value = response.body().get("value");
        assert value != null;

        return mapper.convertValue(value, Credential.class);
    }

    /**
     * <p>Creates or updates a credential for a specific consumer.</p>
     * @param consumer the consumer identifier (username) for which to create or update the credential
     * @param id the ID of the credential to create or update
     * @param credential the credential request object containing the details of the credential to create or update
     * @throws java.util.NoSuchElementException if the credential is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Credential} object representing the created or updated credential for the specified consumer.
     */
    @NonNull public Credential apply(@NonNull UserNamed consumer, @NonNull String id, @NonNull CredentialRequest credential) {

        HttpRequest request;
        try {
            request = properties
                    .newRequest(BASE_PATH.resolve(consumer.getUsername() + "/credentials/" + id))
                    .PUT(new JacksonBodyPublisher(mapper, credential))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        executor.process(request);

        return findById(consumer, id);
    }

    /**
     * <p>Deletes a specific credential by its ID for a given consumer.</p>
     * @param consumer the consumer identifier (username) for which to delete the credential
     * @param id the ID of the credential to delete
     * @throws java.util.NoSuchElementException if the credential is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull UserNamed consumer, @NonNull String id) {

        var request = properties
                .newRequest(BASE_PATH.resolve(consumer.getUsername() + "/credentials/" + id))
                .DELETE()
                .build();

        executor.process(request);
    }
}
