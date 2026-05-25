package com.nike.wingtips.lightstep;

import com.nike.wingtips.Span;
import com.nike.wingtips.TraceAndSpanIdGenerator;
import com.nike.wingtips.lifecyclelistener.SpanLifecycleListener;
import com.lightstep.tracer.jre.JRETracer;
import com.lightstep.tracer.shared.SpanBuilder;
import com.lightstep.tracer.shared.SpanContext;
import org.apache.commons.codec.digest.DigestUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import static java.util.Objects.requireNonNull;

/**
 * A {@link SpanLifecycleListener} that converts Wingtips {@link Span}s to [LightStep implementation of] an OpenTracing
 * {@link io.opentracing.Span}, and sends that data to the LightStep Satellites via
 * the {@link JRETracer}.
 *
 * We're adapting some of the prior work built in the Wingtips Zipkin2 plugin to handle conversion of span/trace/parent
 * IDs as well as frequency gates for exception logging.
 *
 * Required options used in the constructor are the LightStep access token (generated in project settings within
 * LightStep), service name (which will be assigned to all spans), Satellite URL and Satellite Port, which should both
 * reflect the address for the load balancer in front of the LightStep Satellites.
 *
 * @author parker@lightstep.com
 */
@SuppressWarnings("WeakerAccess")
public class WingtipsToLightStepLifecycleListener implements SpanLifecycleListener {

    // we borrowed the logging and exception log rate limiting from the Zipkin plugin.
    private final Logger lightStepToWingtipsLogger = LoggerFactory.getLogger("LIGHTSTEP_SPAN_CONVERSION_OR_HANDLING_ERROR");

    private final AtomicLong spanHandlingErrorCounter = new AtomicLong(0);

    private long lastSpanHandlingErrorLogTimeEpochMillis = 0;

    private static final long MIN_SPAN_HANDLING_ERROR_LOG_INTERVAL_MILLIS = TimeUnit.SECONDS.toMillis(60);

    protected final JRETracer tracer;

    // Basic constructor which requires values to configure tracer and point span traffic from the transport library
    // to the LightStep Satellites.
    public WingtipsToLightStepLifecycleListener(@NotNull String serviceName, @NotNull String accessToken, @NotNull String satelliteUrl, int satellitePort) {
        this(buildJreTracerFromOptions(serviceName, accessToken, satelliteUrl, satellitePort));
    }

    public WingtipsToLightStepLifecycleListener(@NotNull JRETracer tracer) {
        requireNonNull(tracer, "tracer cannot be null.");
        this.tracer = tracer;
    }

    @NotNull
    private static JRETracer buildJreTracerFromOptions(@NotNull String serviceName, @NotNull String accessToken, @NotNull String satelliteUrl, int satellitePort) {
        requireNonNull(serviceName, "serviceName cannot be null.");
        requireNonNull(accessToken, "accessToken cannot be null.");
        requireNonNull(satelliteUrl, "satelliteUrl cannot be null.");
        try {
            return new JRETracer(new com.lightstep.tracer.shared.Options.OptionsBuilder().withAccessToken(accessToken).withComponentName(serviceName).withCollectorHost(satelliteUrl).withCollectorPort(satellitePort).withVerbosity(1).build());
        } catch (Exception ex) {
            throw new RuntimeException("There was an error initializing the LightStep tracer.", ex);
        }
    }

    @Override
    public void spanSampled(Span wingtipsSpan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void spanStarted(Span wingtipsSpan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean shouldReportCompletedSpan(Span span) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void spanCompleted(Span wingtipsSpan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO: The sanitization logic is a copy/paste from WingtipsToZipkinSpanConverterDefaultImpl. We should figure out
    //       a way to share the code. We could move it to wingtips-core, but this uses DigestUtils, and we don't want
    //       to add that dependency to wingtips-core.
    protected String sanitizeIdIfNecessary(final String originalId, final boolean allow128Bit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isLowerHex(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Copied from {@link zipkin2.Span#validateHex(String)} and slightly modified.
     *
     * @param id The ID to check for hexadecimal conformity.
     * @param allowUppercase Pass true to allow uppercase A-F letters, false to force lowercase-hexadecimal check
     * (only a-f letters allowed).
     *
     * @return true if the given id is hexadecimal, false if there are any characters that are not hexadecimal, with
     * the {@code allowUppercase} parameter determining whether uppercase hex characters are allowed.
     */
    protected boolean isHex(String id, boolean allowUppercase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isAllowedNumChars(final String id, final boolean allow128Bit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final char[] MAX_LONG_AS_CHAR_ARRY = String.valueOf(Long.MAX_VALUE).toCharArray();

    private static final int MIN_OR_MAX_LONG_NUM_DIGITS = MAX_LONG_AS_CHAR_ARRY.length;

    private static final char[] ABS_MIN_LONG_AS_CHAR_ARRY = String.valueOf(Long.MIN_VALUE).substring(1).toCharArray();

    static {
        // Sanity check that MAX_LONG_AS_CHAR_ARRY and ABS_MIN_LONG_AS_CHAR_ARRY have the same number of chars.
        assert MAX_LONG_AS_CHAR_ARRY.length == ABS_MIN_LONG_AS_CHAR_ARRY.length;
    }

    protected Long attemptToConvertToLong(final String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isWithinRangeOfJavaLongMinAndMax(String longAsString, int numDigits, boolean firstCharIsDash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String attemptToSanitizeAsUuid(String originalId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String stripDashesAndConvertToLowercase(String orig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
