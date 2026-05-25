package com.nike.wingtips.tags;

import com.nike.internal.util.StringUtils;
import com.nike.wingtips.Span;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Applies {@code Zipkin} standard tags for:
 * <ul>
 *     <li>http.method</li>
 *     <li>http.path</li>
 *     <li>http.url</li>
 *     <li>http.route</li>
 *     <li>http.status_code</li>
 *     <li>error</li>
 * </ul>
 *
 * The following known Zipkin tags are <strong>unimplemented</strong> in this strategy:
 * <ul>
 *     <li>http.request.size</li>
 *     <li>http.response.size</li>
 *     <li>http.host</li>
 * </ul>
 *
 * @param <REQ> The expected request object type to be inspected
 * @param <RES> The expected response object type to be inspected
 *
 * @see <a href='https://github.com/openzipkin/brave/tree/master/instrumentation/http#span-data-policy'>Zipkin's Span Data Policy</a>
 *
 * @author Brandon Currie
 * @author Nic Munroe
 */
public class ZipkinHttpTagStrategy<REQ, RES> extends HttpTagAndSpanNamingStrategy<REQ, RES> {

    @SuppressWarnings("WeakerAccess")
    protected static final ZipkinHttpTagStrategy<?, ?> DEFAULT_INSTANCE = new ZipkinHttpTagStrategy<>();

    /**
     * @return A reusable, thread-safe, singleton instance of this class that can be used by anybody who wants to use
     * this class and does not need any customization.
     */
    @SuppressWarnings("unchecked")
    public static <REQ, RES> ZipkinHttpTagStrategy<REQ, RES> getDefaultInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void doHandleRequestTagging(@NotNull Span span, @NotNull REQ request, @NotNull HttpTagAndSpanNamingAdapter<REQ, ?> adapter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void doHandleResponseAndErrorTagging(@NotNull Span span, @Nullable REQ request, @Nullable RES response, @Nullable Throwable error, @NotNull HttpTagAndSpanNamingAdapter<REQ, RES> adapter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("WeakerAccess")
    protected void addErrorTagToSpan(Span span, String errorTagValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
