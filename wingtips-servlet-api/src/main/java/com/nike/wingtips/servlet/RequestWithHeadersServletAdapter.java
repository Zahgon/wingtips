package com.nike.wingtips.servlet;

import com.nike.wingtips.http.RequestWithHeaders;
import javax.servlet.http.HttpServletRequest;

/**
 * Adapter for {@link HttpServletRequest} so that it can be used as a {@link RequestWithHeaders}.
 *
 * @author Nic Munroe
 */
public class RequestWithHeadersServletAdapter implements RequestWithHeaders {

    private final HttpServletRequest httpServletRequest;

    public RequestWithHeadersServletAdapter(HttpServletRequest httpServletRequest) {
        if (httpServletRequest == null)
            throw new IllegalArgumentException("httpServletRequest cannot be null");
        this.httpServletRequest = httpServletRequest;
    }

    @Override
    public String getHeader(String headerName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getAttribute(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
