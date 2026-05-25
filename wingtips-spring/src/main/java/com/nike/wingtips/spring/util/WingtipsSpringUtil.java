package com.nike.wingtips.spring.util;

import com.nike.internal.util.Pair;
import com.nike.wingtips.Span;
import com.nike.wingtips.Tracer;
import com.nike.wingtips.http.HttpRequestTracingUtils;
import com.nike.wingtips.spring.interceptor.WingtipsAsyncClientHttpRequestInterceptor;
import com.nike.wingtips.spring.interceptor.WingtipsClientHttpRequestInterceptor;
import com.nike.wingtips.spring.interceptor.tag.SpringHttpClientTagAdapter;
import com.nike.wingtips.spring.util.asynchelperwrapper.FailureCallbackWithTracing;
import com.nike.wingtips.spring.util.asynchelperwrapper.ListenableFutureCallbackWithTracing;
import com.nike.wingtips.spring.util.asynchelperwrapper.SuccessCallbackWithTracing;
import com.nike.wingtips.tags.HttpTagAndSpanNamingAdapter;
import com.nike.wingtips.tags.HttpTagAndSpanNamingStrategy;
import com.nike.wingtips.tags.NoOpHttpTagAdapter;
import com.nike.wingtips.tags.NoOpHttpTagStrategy;
import com.nike.wingtips.tags.ZipkinHttpTagStrategy;
import com.nike.wingtips.util.TracingState;
import org.slf4j.MDC;
import org.springframework.http.HttpMessage;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.util.concurrent.FailureCallback;
import org.springframework.util.concurrent.ListenableFutureCallback;
import org.springframework.util.concurrent.SuccessCallback;
import org.springframework.web.client.AsyncRestTemplate;
import org.springframework.web.client.RestTemplate;
import java.util.Deque;
import java.util.Map;

/**
 * Contains helper methods for integrating Wingtips in a Spring environment. In particular there are helpers for
 * creating a {@link RestTemplate} or {@link AsyncRestTemplate} with Wingtips tracing interceptors ({@link
 * WingtipsClientHttpRequestInterceptor} or {@link WingtipsAsyncClientHttpRequestInterceptor}) already applied.
 *
 * @author <a href="mailto:ales.justin@jboss.org">Ales Justin</a>
 * @author Nic Munroe
 */
@SuppressWarnings("WeakerAccess")
public class WingtipsSpringUtil {

    /**
     * Intentionally protected - use the static methods.
     */
    protected WingtipsSpringUtil() {
        // Do nothing
    }

    /**
     * @return A new {@link RestTemplate} instance with a {@link WingtipsClientHttpRequestInterceptor} already added
     * and configured to surround downstream calls with a subspan, and using the default
     * {@link HttpTagAndSpanNamingStrategy} and {@link HttpTagAndSpanNamingAdapter} ({@link ZipkinHttpTagStrategy} and
     * {@link SpringHttpClientTagAdapter}).
     */
    public static RestTemplate createTracingEnabledRestTemplate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param surroundCallsWithSubspan Pass in true to have the returned {@link RestTemplate} surround all calls with
     * a subspan and propagate the subspan's tracing info, or false to have only the current span propagated at the
     * time of the call (no subspan).
     * @return A new {@link RestTemplate} instance with a {@link WingtipsClientHttpRequestInterceptor} already added
     * and with the subspan option on or off depending on the value of the {@code surroundCallsWithSubspan} argument,
     * and using the default {@link HttpTagAndSpanNamingStrategy} and {@link HttpTagAndSpanNamingAdapter}
     * ({@link ZipkinHttpTagStrategy} and {@link SpringHttpClientTagAdapter}).
     */
    public static RestTemplate createTracingEnabledRestTemplate(boolean surroundCallsWithSubspan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param tagAndNamingStrategy The span tag and naming strategy to use - cannot be null. If you really want no
     * tag and naming strategy, then pass in {@link NoOpHttpTagStrategy#getDefaultInstance()}.
     * @param tagAndNamingAdapter The tag and naming adapter to use - cannot be null. If you really want no tag and
     * naming adapter, then pass in {@link NoOpHttpTagAdapter#getDefaultInstance()}.
     * @return A new {@link RestTemplate} instance with a {@link WingtipsClientHttpRequestInterceptor}
     * already added, and with the subspan option and tag/naming strategy and adapter set to the given arguments.
     */
    public static RestTemplate createTracingEnabledRestTemplate(boolean surroundCallsWithSubspan, HttpTagAndSpanNamingStrategy<HttpRequest, ClientHttpResponse> tagAndNamingStrategy, HttpTagAndSpanNamingAdapter<HttpRequest, ClientHttpResponse> tagAndNamingAdapter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return A new {@link AsyncRestTemplate} instance with a {@link WingtipsAsyncClientHttpRequestInterceptor}
     * already added and configured to surround downstream calls with a subspan, and using the default
     * {@link HttpTagAndSpanNamingStrategy} and {@link HttpTagAndSpanNamingAdapter} ({@link ZipkinHttpTagStrategy} and
     * {@link SpringHttpClientTagAdapter}).
     */
    public static AsyncRestTemplate createTracingEnabledAsyncRestTemplate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param surroundCallsWithSubspan Pass in true to have the returned {@link AsyncRestTemplate} surround all calls
     * with a subspan and propagate the subspan's tracing info, or false to have only the current span propagated at
     * the time of the call (no subspan).
     * @return A new {@link AsyncRestTemplate} instance with a {@link WingtipsAsyncClientHttpRequestInterceptor}
     * already added and with the subspan option on or off depending on the value of the {@code
     * surroundCallsWithSubspan} argument, and using the default {@link HttpTagAndSpanNamingStrategy} and
     * {@link HttpTagAndSpanNamingAdapter} ({@link ZipkinHttpTagStrategy} and {@link SpringHttpClientTagAdapter}).
     */
    public static AsyncRestTemplate createTracingEnabledAsyncRestTemplate(boolean surroundCallsWithSubspan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param tagAndNamingStrategy The span tag and naming strategy to use - cannot be null. If you really want no
     * tag and naming strategy, then pass in {@link NoOpHttpTagStrategy#getDefaultInstance()}.
     * @param tagAndNamingAdapter The tag and naming adapter to use - cannot be null. If you really want no tag and
     * naming adapter, then pass in {@link NoOpHttpTagAdapter#getDefaultInstance()}.
     * @return A new {@link AsyncRestTemplate} instance with a {@link WingtipsAsyncClientHttpRequestInterceptor}
     * already added, and with the subspan option and tag/naming strategy and adapter set to the given arguments.
     */
    public static AsyncRestTemplate createTracingEnabledAsyncRestTemplate(boolean surroundCallsWithSubspan, HttpTagAndSpanNamingStrategy<HttpRequest, ClientHttpResponse> tagAndNamingStrategy, HttpTagAndSpanNamingAdapter<HttpRequest, ClientHttpResponse> tagAndNamingAdapter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the tracing headers on the given {@link HttpMessage#getHeaders()} with values from the given {@link Span}.
     * Does nothing if any of the given arguments are null (i.e. it is safe to pass null, but nothing will happen).
     * Usually you'd want to use one of the interceptors to handle tracing propagation for you
     * ({@link WingtipsClientHttpRequestInterceptor} or {@link WingtipsAsyncClientHttpRequestInterceptor}), however
     * you can call this method to do manual propagation if needed.
     *
     * <p>This method conforms to the <a href="https://github.com/openzipkin/b3-propagation">B3 propagation spec</a>.
     *
     * @param httpMessage The {@link HttpMessage} to set tracing headers on. Can be null - if this is null then this
     * method will do nothing.
     * @param span The {@link Span} to get the tracing info from to set on the headers. Can be null - if this is null
     * then this method will do nothing.
     */
    public static void propagateTracingHeaders(HttpMessage httpMessage, Span span) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param method The HTTP method.
     * @return "UNKNOWN_HTTP_METHOD" if the method is null, otherwise {@link HttpMethod#name()}.
     */
    public static String getRequestMethodAsString(HttpMethod method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return A {@link SuccessCallback} that wraps the given original so that the <b>current thread's</b> tracing and MDC
     * information is registered with the thread and therefore available during execution and unregistered after
     * execution.
     *
     * <p>NOTE: The current thread's tracing and MDC info will be extracted using {@link
     * Tracer#getCurrentSpanStackCopy()} and {@link MDC#getCopyOfContextMap()}.
     */
    public static <T> SuccessCallback<T> successCallbackWithTracing(SuccessCallback<T> successCallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return A {@link SuccessCallback} that wraps the given original so that the given distributed tracing and MDC
     * information is registered with the thread and therefore available during execution and unregistered after
     * execution. You can pass in a {@link TracingState} for clearer less verbose code since it extends
     * {@code Pair<Deque<Span>, Map<String, String>>}.
     */
    public static <T> SuccessCallback<T> successCallbackWithTracing(SuccessCallback<T> successCallback, Pair<Deque<Span>, Map<String, String>> threadInfoToLink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return A {@link SuccessCallback} that wraps the given original so that the given distributed tracing and MDC
     * information is registered with the thread and therefore available during execution and unregistered after
     * execution.
     */
    public static <T> SuccessCallback<T> successCallbackWithTracing(SuccessCallback<T> successCallback, Deque<Span> spanStackToLink, Map<String, String> mdcContextMapToLink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return A {@link FailureCallback} that wraps the given original so that the <b>current thread's</b> tracing and MDC
     * information is registered with the thread and therefore available during execution and unregistered after
     * execution.
     *
     * <p>NOTE: The current thread's tracing and MDC info will be extracted using {@link
     * Tracer#getCurrentSpanStackCopy()} and {@link MDC#getCopyOfContextMap()}.
     */
    public static FailureCallback failureCallbackWithTracing(FailureCallback failureCallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return A {@link FailureCallback} that wraps the given original so that the given distributed tracing and MDC
     * information is registered with the thread and therefore available during execution and unregistered after
     * execution. You can pass in a {@link TracingState} for clearer less verbose code since it extends
     * {@code Pair<Deque<Span>, Map<String, String>>}.
     */
    public static FailureCallback failureCallbackWithTracing(FailureCallback failureCallback, Pair<Deque<Span>, Map<String, String>> threadInfoToLink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return A {@link FailureCallback} that wraps the given original so that the given distributed tracing and MDC
     * information is registered with the thread and therefore available during execution and unregistered after
     * execution.
     */
    public static FailureCallback failureCallbackWithTracing(FailureCallback failureCallback, Deque<Span> spanStackToLink, Map<String, String> mdcContextMapToLink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return A {@link ListenableFutureCallback} that wraps the given original so that the <b>current thread's</b> tracing and MDC
     * information is registered with the thread and therefore available during execution and unregistered after
     * execution.
     *
     * <p>NOTE: The current thread's tracing and MDC info will be extracted using {@link
     * Tracer#getCurrentSpanStackCopy()} and {@link MDC#getCopyOfContextMap()}.
     */
    public static <T> ListenableFutureCallback<T> listenableFutureCallbackWithTracing(ListenableFutureCallback<T> listenableFutureCallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return A {@link ListenableFutureCallback} that wraps the given original so that the given distributed tracing and MDC
     * information is registered with the thread and therefore available during execution and unregistered after
     * execution. You can pass in a {@link TracingState} for clearer less verbose code since it extends
     * {@code Pair<Deque<Span>, Map<String, String>>}.
     */
    public static <T> ListenableFutureCallback<T> listenableFutureCallbackWithTracing(ListenableFutureCallback<T> listenableFutureCallback, Pair<Deque<Span>, Map<String, String>> threadInfoToLink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return A {@link ListenableFutureCallback} that wraps the given original so that the given distributed tracing and MDC
     * information is registered with the thread and therefore available during execution and unregistered after
     * execution.
     */
    public static <T> ListenableFutureCallback<T> listenableFutureCallbackWithTracing(ListenableFutureCallback<T> listenableFutureCallback, Deque<Span> spanStackToLink, Map<String, String> mdcContextMapToLink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
