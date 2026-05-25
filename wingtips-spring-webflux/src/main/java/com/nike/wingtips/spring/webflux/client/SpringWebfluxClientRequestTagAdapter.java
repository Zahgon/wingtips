package com.nike.wingtips.spring.webflux.client;

import com.nike.wingtips.tags.HttpTagAndSpanNamingAdapter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import java.util.List;

/**
 * Extension of {@link HttpTagAndSpanNamingAdapter} that knows how to handle Spring WebFlux {@link ClientRequest}
 * and {@link ClientResponse} objects. Intended to be used by {@link WingtipsSpringWebfluxExchangeFilterFunction}.
 */
public class SpringWebfluxClientRequestTagAdapter extends HttpTagAndSpanNamingAdapter<ClientRequest, ClientResponse> {

    protected static final SpringWebfluxClientRequestTagAdapter DEFAULT_INSTANCE = new SpringWebfluxClientRequestTagAdapter();

    /**
     * @return A reusable, thread-safe, singleton instance of this class that can be used by anybody who wants to use
     * this class and does not need any customization.
     */
    public static SpringWebfluxClientRequestTagAdapter getDefaultInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestUrl(@Nullable ClientRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Integer getResponseHttpStatus(@Nullable ClientResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestHttpMethod(@Nullable ClientRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestPath(@Nullable ClientRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestUriPathTemplate(@Nullable ClientRequest request, @Nullable ClientResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getHeaderSingleValue(@Nullable ClientRequest request, @NotNull String headerKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public List<String> getHeaderMultipleValue(@Nullable ClientRequest request, @NotNull String headerKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getSpanHandlerTagValue(@Nullable ClientRequest request, @Nullable ClientResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
