package com.nike.wingtips.tags;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.List;

/**
 * A no-op implementation of {@link HttpTagAndSpanNamingAdapter}. All methods will return null.
 *
 * @author Nic Munroe
 */
public class NoOpHttpTagAdapter<REQ, RES> extends HttpTagAndSpanNamingAdapter<REQ, RES> {

    @SuppressWarnings("WeakerAccess")
    protected static final NoOpHttpTagAdapter<?, ?> DEFAULT_INSTANCE = new NoOpHttpTagAdapter<>();

    /**
     * @return A reusable, thread-safe, singleton instance of this class that can be used by anybody who wants to use
     * this class and does not need any customization.
     */
    @SuppressWarnings("unchecked")
    public static <REQ, RES> NoOpHttpTagAdapter<REQ, RES> getDefaultInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getErrorResponseTagValue(@Nullable RES response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestUrl(@Nullable REQ request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestPath(@Nullable REQ request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Integer getResponseHttpStatus(@Nullable RES response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestHttpMethod(@Nullable REQ request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getHeaderSingleValue(@Nullable REQ request, @NotNull String headerKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public List<String> getHeaderMultipleValue(@Nullable REQ request, @NotNull String headerKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getSpanNamePrefix(@Nullable REQ request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getInitialSpanName(@Nullable REQ request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getFinalSpanName(@Nullable REQ request, @Nullable RES response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestUriPathTemplate(@Nullable REQ request, @Nullable RES response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getSpanHandlerTagValue(@Nullable REQ request, @Nullable RES response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
