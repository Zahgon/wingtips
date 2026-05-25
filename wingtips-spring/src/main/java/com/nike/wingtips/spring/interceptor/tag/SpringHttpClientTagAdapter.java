package com.nike.wingtips.spring.interceptor.tag;

import com.nike.wingtips.tags.HttpTagAndSpanNamingAdapter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.AsyncClientHttpRequest;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.support.HttpRequestWrapper;
import java.io.IOException;
import java.util.List;

/**
 * Extension of {@link HttpTagAndSpanNamingAdapter} that knows how to handle Spring {@link HttpRequest} and
 * {@link ClientHttpResponse} objects.
 */
public class SpringHttpClientTagAdapter extends HttpTagAndSpanNamingAdapter<HttpRequest, ClientHttpResponse> {

    @SuppressWarnings("WeakerAccess")
    protected static final SpringHttpClientTagAdapter DEFAULT_INSTANCE = new SpringHttpClientTagAdapter();

    /**
     * @return A reusable, thread-safe, singleton instance of this class that can be used by anybody who wants to use
     * this class and does not need any customization.
     */
    @SuppressWarnings("unchecked")
    public static SpringHttpClientTagAdapter getDefaultInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestUrl(@Nullable HttpRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Integer getResponseHttpStatus(@Nullable ClientHttpResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestHttpMethod(@Nullable HttpRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestUriPathTemplate(@Nullable HttpRequest request, @Nullable ClientHttpResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestPath(@Nullable HttpRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getHeaderSingleValue(@Nullable HttpRequest request, @NotNull String headerKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public List<String> getHeaderMultipleValue(@Nullable HttpRequest request, @NotNull String headerKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getSpanHandlerTagValue(@Nullable HttpRequest request, @Nullable ClientHttpResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
