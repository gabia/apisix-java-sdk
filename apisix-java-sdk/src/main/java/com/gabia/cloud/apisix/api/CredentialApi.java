package com.gabia.cloud.apisix.api;

import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.RequestBodySerializer;
import com.gabia.cloud.apisix.component.ResponseBodyConverter;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Credential;
import com.gabia.cloud.apisix.model.CredentialRequest;
import com.gabia.cloud.apisix.model.UserNamed;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class CredentialApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/consumers/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ApiSixRequestExecutor executor;

    @NonNull private final RequestBodySerializer serializer;

    @NonNull private final ResponseBodyConverter converter;

    /**
     * <p>Finds all credentials for a specific consumer.</p>
     * @param consumer the consumer identifier (username) for which to find credentials
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link Credential} objects representing all credentials for the specified consumer.
     */
    @NonNull public Iterable<Credential> findAll(@NonNull UserNamed consumer) {

        return new ApisixResponseIterable<>(
                properties,
                executor,
                converter,
                properties.getHost().resolve(BASE_PATH.resolve(consumer.getUsername() + "/credentials")),
                Credential.class);
    }

    /**
     * <p>Finds a specific credential by its ID for a given consumer.</p>
     * @param consumer the consumer identifier (username) for which to find the credential
     * @param id the ID of the credential to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Credential} object representing the credential with the specified ID for the given consumer, or null if not found.
     */
    @Nullable public Credential findById(@NonNull UserNamed consumer, @NonNull String id) {

        var request = properties
                .newRequest(BASE_PATH.resolve(consumer.getUsername() + "/credentials/" + id))
                .GET()
                .build();

        try {
            var response = executor.process(request);
            if (response.statusCode() == 404) {
                response.body().close();
                return null;
            }
            try (var body = response.body()) {
                return converter.convertValue(body, Credential.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Creates or updates a credential for a specific consumer.</p>
     * @param consumer the consumer identifier (username) for which to create or update the credential
     * @param id the ID of the credential to create or update
     * @param credential the credential request object containing the details of the credential to create or update
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Credential} object representing the created or updated credential for the specified consumer.
     */
    @NonNull public Credential apply(@NonNull UserNamed consumer, @NonNull String id, @NonNull CredentialRequest credential) {

        HttpRequest request;
        try {
            request = properties
                    .newRequest(BASE_PATH.resolve(consumer.getUsername() + "/credentials/" + id))
                    .PUT(serializer.create(credential))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        var result = findById(consumer, id);
        assert result != null;

        return result;
    }

    /**
     * <p>Deletes a specific credential by its ID for a given consumer.</p>
     * @param consumer the consumer identifier (username) for which to delete the credential
     * @param id the ID of the credential to delete
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull UserNamed consumer, @NonNull String id) {

        var request = properties
                .newRequest(BASE_PATH.resolve(consumer.getUsername() + "/credentials/" + id))
                .DELETE()
                .build();

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }
}
