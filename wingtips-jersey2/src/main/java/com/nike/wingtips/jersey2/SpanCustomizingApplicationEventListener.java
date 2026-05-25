package com.nike.wingtips.jersey2;

import com.nike.wingtips.tags.KnownZipkinTags;
import org.glassfish.jersey.server.ContainerRequest;
import org.glassfish.jersey.server.ExtendedUriInfo;
import org.glassfish.jersey.server.internal.routing.RoutingContext;
import org.glassfish.jersey.server.monitoring.ApplicationEvent;
import org.glassfish.jersey.server.monitoring.ApplicationEventListener;
import org.glassfish.jersey.server.monitoring.RequestEvent;
import org.glassfish.jersey.server.monitoring.RequestEventListener;
import org.glassfish.jersey.uri.UriTemplate;
import java.util.List;
import javax.inject.Inject;
import javax.ws.rs.ext.Provider;
import static org.glassfish.jersey.server.monitoring.RequestEvent.Type.REQUEST_MATCHED;

/**
 * This sets the request property "http.route" so that it can be used in naming the HTTP span.
 *
 * <p>This is intended to be used in Jersey 2 environments that are also using the Wingtips {@code
 * RequestTracingFilter}.
 *
 * <p>NOTE: This class was mostly copied from Zipkin's
 * <a href="https://github.com/openzipkin/brave/blob/1cffdc124647643800f624f0499dabffcabf649b/instrumentation/jersey-server/src/main/java/brave/jersey/server/SpanCustomizingApplicationEventListener.java">
 * SpanCustomizingApplicationEventListener
 * </a>.
 */
@Provider
@SuppressWarnings("WeakerAccess")
public class SpanCustomizingApplicationEventListener implements ApplicationEventListener, RequestEventListener {

    @Inject
    SpanCustomizingApplicationEventListener() {
    }

    public static SpanCustomizingApplicationEventListener create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onEvent(ApplicationEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RequestEventListener onRequest(RequestEvent requestEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onEvent(RequestEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This returns the matched template as defined by a base URL and path expressions.
     *
     * <p>Matched templates are pairs of (resource path, method path) added with
     * {@link RoutingContext#pushTemplates(UriTemplate, UriTemplate)}.
     * This code skips redundant slashes from either source caused by Path("/") or Path("").
     */
    protected String route(ContainerRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
