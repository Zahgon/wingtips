package com.nike.wingtips.servlet;

import com.nike.wingtips.Span;
import com.nike.wingtips.Tracer;
import com.nike.wingtips.servlet.ServletRuntime.Servlet3Runtime;
import com.nike.wingtips.tags.HttpTagAndSpanNamingAdapter;
import com.nike.wingtips.tags.HttpTagAndSpanNamingStrategy;
import com.nike.wingtips.tags.NoOpHttpTagAdapter;
import com.nike.wingtips.tags.NoOpHttpTagStrategy;
import com.nike.wingtips.util.TracingState;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.servlet.AsyncContext;
import javax.servlet.AsyncEvent;
import javax.servlet.AsyncListener;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import static com.nike.wingtips.util.AsyncWingtipsHelperJava7.runnableWithTracing;

/**
 * Helper class for {@link Servlet3Runtime} that implements {@link AsyncListener}, whose job is to complete the
 * overall request span when an async servlet request finishes. You should not need to worry about this class - it
 * is an internal implementation detail for {@link Servlet3Runtime}.
 *
 * @author Nic Munroe
 */
@SuppressWarnings("WeakerAccess")
class WingtipsRequestSpanCompletionAsyncListener implements AsyncListener {

    protected final TracingState originalRequestTracingState;

    // Used to prevent two threads from trying to close the span at the same time
    protected final AtomicBoolean alreadyCompleted = new AtomicBoolean(false);

    protected final HttpTagAndSpanNamingStrategy<HttpServletRequest, HttpServletResponse> tagAndNamingStrategy;

    protected final HttpTagAndSpanNamingAdapter<HttpServletRequest, HttpServletResponse> tagAndNamingAdapter;

    WingtipsRequestSpanCompletionAsyncListener(TracingState originalRequestTracingState, HttpTagAndSpanNamingStrategy<HttpServletRequest, HttpServletResponse> tagAndNamingStrategy, HttpTagAndSpanNamingAdapter<HttpServletRequest, HttpServletResponse> tagAndNamingAdapter) {
        this.originalRequestTracingState = originalRequestTracingState;
        // We should never get a null tag strategy or tag adapter in reality, but just in case we do, default to
        //      the no-op impls.
        if (tagAndNamingStrategy == null) {
            tagAndNamingStrategy = NoOpHttpTagStrategy.getDefaultInstance();
        }
        if (tagAndNamingAdapter == null) {
            tagAndNamingAdapter = NoOpHttpTagAdapter.getDefaultInstance();
        }
        this.tagAndNamingStrategy = tagAndNamingStrategy;
        this.tagAndNamingAdapter = tagAndNamingAdapter;
    }

    @Override
    public void onComplete(AsyncEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onTimeout(AsyncEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onError(AsyncEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onStartAsync(AsyncEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Does the work of doing the final span tagging and naming, and completes the span for {@link
     * #originalRequestTracingState}. The request, response, and any error needed for the tagging/naming are pulled
     * from the given {@link AsyncEvent}. This method is configured to only ever execute once (via the
     * {@link #alreadyCompleted} atomic boolean) - subsequent calls will return immediately without doing anything.
     *
     * @param event The {@link AsyncEvent} that triggered finalizing the request span.
     */
    @SuppressWarnings("deprecation")
    protected void completeRequestSpan(AsyncEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
