package com.nike.wingtips.apache.httpclient.tag;

import com.nike.wingtips.tags.HttpTagAndSpanNamingAdapter;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

/**
 * Extension of {@link HttpTagAndSpanNamingAdapter} that knows how to handle Apache {@link HttpRequest} and
 * {@link HttpResponse} objects.
 */
public class ApacheHttpClientTagAdapter extends HttpTagAndSpanNamingAdapter<HttpRequest, HttpResponse> {

    @SuppressWarnings("WeakerAccess")
    protected static final ApacheHttpClientTagAdapter DEFAULT_INSTANCE = new ApacheHttpClientTagAdapter();

    /**
     * @return A reusable, thread-safe, singleton instance of this class that can be used by anybody who wants to use
     * this class and does not need any customization.
     */
    @SuppressWarnings("unchecked")
    public static ApacheHttpClientTagAdapter getDefaultInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestPath(@Nullable HttpRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("WeakerAccess")
    protected String stripQueryString(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Integer getResponseHttpStatus(@Nullable HttpResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestHttpMethod(@Nullable HttpRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestUriPathTemplate(@Nullable HttpRequest request, @Nullable HttpResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestUrl(@Nullable HttpRequest request) {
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
    public String getSpanHandlerTagValue(@Nullable HttpRequest request, @Nullable HttpResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
