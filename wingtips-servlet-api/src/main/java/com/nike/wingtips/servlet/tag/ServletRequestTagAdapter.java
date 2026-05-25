package com.nike.wingtips.servlet.tag;

import com.nike.internal.util.StringUtils;
import com.nike.wingtips.servlet.HttpSpanFactory;
import com.nike.wingtips.tags.HttpTagAndSpanNamingAdapter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Extension of {@link HttpTagAndSpanNamingAdapter} that knows how to handle Servlet {@link HttpServletRequest} and
 * {@link HttpServletResponse} objects.
 */
public class ServletRequestTagAdapter extends HttpTagAndSpanNamingAdapter<HttpServletRequest, HttpServletResponse> {

    @SuppressWarnings("WeakerAccess")
    protected static final ServletRequestTagAdapter DEFAULT_INSTANCE = new ServletRequestTagAdapter();

    /**
     * @return A reusable, thread-safe, singleton instance of this class that can be used by anybody who wants to use
     * this class and does not need any customization.
     */
    @SuppressWarnings("unchecked")
    public static ServletRequestTagAdapter getDefaultInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Since this class represents server requests/responses (not clients), we only want to consider HTTP status codes
     * greater than or equal to 500 to be an error. From a server's perspective, a 4xx response is the correct
     * response to a bad request, and should therefore not be considered an error (again, from the server's
     * perspective - the client may feel differently).
     *
     * @param response The response object.
     * @return The value of {@link #getResponseHttpStatus(HttpServletResponse)} if it is greater than or equal to 500,
     * or null otherwise.
     */
    @Override
    @Nullable
    public String getErrorResponseTagValue(@Nullable HttpServletResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestUrl(@Nullable HttpServletRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Integer getResponseHttpStatus(@Nullable HttpServletResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestHttpMethod(@Nullable HttpServletRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestPath(@Nullable HttpServletRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getRequestUriPathTemplate(@Nullable HttpServletRequest request, @Nullable HttpServletResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getHeaderSingleValue(@Nullable HttpServletRequest request, @NotNull String headerKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public List<String> getHeaderMultipleValue(@Nullable HttpServletRequest request, @NotNull String headerKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getSpanHandlerTagValue(@Nullable HttpServletRequest request, @Nullable HttpServletResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
