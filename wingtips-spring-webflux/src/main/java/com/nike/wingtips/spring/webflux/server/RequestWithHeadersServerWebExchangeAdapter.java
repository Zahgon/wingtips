package com.nike.wingtips.spring.webflux.server;

import com.nike.wingtips.http.RequestWithHeaders;
import org.jetbrains.annotations.NotNull;
import org.springframework.web.server.ServerWebExchange;

/**
 * A {@link RequestWithHeaders} that pulls request headers and attributes from a {@link ServerWebExchange}.
 *
 * @author Nic Munroe
 */
public class RequestWithHeadersServerWebExchangeAdapter implements RequestWithHeaders {

    @SuppressWarnings("WeakerAccess")
    @NotNull
    protected final ServerWebExchange exchange;

    @SuppressWarnings("ConstantConditions")
    public RequestWithHeadersServerWebExchangeAdapter(@NotNull ServerWebExchange exchange) {
        if (exchange == null) {
            throw new NullPointerException("exchange cannot be null");
        }
        this.exchange = exchange;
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
