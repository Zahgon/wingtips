package com.nike.wingtips.util.parser;

import com.nike.wingtips.Span;
import com.nike.wingtips.Span.SpanPurpose;
import com.nike.wingtips.Span.TimestampedAnnotation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@SuppressWarnings("WeakerAccess")
public class SpanParser {

    private static final Logger logger = LoggerFactory.getLogger(SpanParser.class);

    // Intentionally protected - use the static methods.
    protected SpanParser() {
        /* do nothing */
    }

    /**
     * The name of the trace ID field when serializing/deserializing to/from JSON (see {@link
     * #convertSpanToJSON(Span)} and {@link #fromJSON(String)}). Corresponds to {@link Span#getTraceId()}.
     */
    public static final String TRACE_ID_FIELD = "traceId";

    /**
     * The name of the parent span ID field when serializing/deserializing to/from JSON (see {@link
     * #convertSpanToJSON(Span)} and {@link #fromJSON(String)}). Corresponds to {@link Span#getParentSpanId()}.
     */
    public static final String PARENT_SPAN_ID_FIELD = "parentSpanId";

    /**
     * The name of the span ID field when serializing/deserializing to/from JSON (see {@link
     * #convertSpanToJSON(Span)} and {@link #fromJSON(String)}). Corresponds to {@link Span#getSpanId()}.
     */
    public static final String SPAN_ID_FIELD = "spanId";

    /**
     * The name of the span name field when serializing/deserializing to/from JSON (see {@link
     * #convertSpanToJSON(Span)} and {@link #fromJSON(String)}). Corresponds to {@link Span#getSpanName()}.
     */
    public static final String SPAN_NAME_FIELD = "spanName";

    /**
     * The name of the sampleable field when serializing/deserializing to/from JSON (see {@link
     * #convertSpanToJSON(Span)} and {@link #fromJSON(String)}). Corresponds to {@link Span#isSampleable()}.
     */
    public static final String SAMPLEABLE_FIELD = "sampleable";

    /**
     * The name of the user ID field when serializing/deserializing to/from JSON (see {@link
     * #convertSpanToJSON(Span)} and {@link #fromJSON(String)}). Corresponds to {@link Span#getUserId()}.
     */
    public static final String USER_ID_FIELD = "userId";

    /**
     * The name of the span purpose field when serializing/deserializing to/from JSON (see {@link
     * #convertSpanToJSON(Span)} and {@link #fromJSON(String)}). Corresponds to {@link Span#getSpanPurpose()}.
     */
    public static final String SPAN_PURPOSE_FIELD = "spanPurpose";

    /**
     * The name of the start-time-in-epoch-micros field when serializing/deserializing to/from JSON (see {@link
     * #convertSpanToJSON(Span)} and {@link #fromJSON(String)}). Corresponds to {@link Span#getSpanStartTimeNanos()}.
     */
    public static final String START_TIME_EPOCH_MICROS_FIELD = "startTimeEpochMicros";

    /**
     * The name of the duration-in-nanoseconds field when serializing/deserializing to/from JSON (see {@link
     * #convertSpanToJSON(Span)} and {@link #fromJSON(String)}). Corresponds to {@link Span#getDurationNanos()}.
     */
    public static final String DURATION_NANOS_FIELD = "durationNanos";

    /**
     * The name of the span tags field when serializing/deserializing to/from JSON (see {@link
     * #convertSpanToJSON(Span)} and {@link #fromJSON(String)}). Corresponds to {@link Span#getTags()}.
     */
    public static final String TAGS_FIELD = "tags";

    /**
     * The name of the field for the list of timestamped annotations when serializing/deserializing to/from JSON (see
     * {@link #convertSpanToJSON(Span)} and {@link #fromJSON(String)}). Corresponds to
     * {@link Span#getTimestampedAnnotations()}.
     */
    public static final String ANNOTATIONS_LIST_FIELD = "annotations";

    /**
     * The name of the timestamp-in-epoch-micros field for the annotation JSON object when serializing/deserializing
     * a span's {@link TimestampedAnnotation} to/from JSON (see {@link #convertSpanToJSON(Span)} and
     * {@link #fromJSON(String)}). Corresponds to {@link TimestampedAnnotation#getTimestampEpochMicros()}.
     */
    public static final String ANNOTATION_SUBOBJECT_TIMESTAMP_FIELD = "timestampEpochMicros";

    /**
     * The name of the value field for the annotation JSON object when serializing/deserializing
     * a span's {@link TimestampedAnnotation} to/from JSON (see {@link #convertSpanToJSON(Span)} and
     * {@link #fromJSON(String)}). Corresponds to {@link TimestampedAnnotation#getValue()}.
     */
    public static final String ANNOTATION_SUBOBJECT_VALUE_FIELD = "value";

    /**
     * The prefix that will be added to every {@link Span#getTags()} tag key when serializing a {@link Span} to
     * key/value format. See {@link #convertSpanToKeyValueFormat(Span)}.
     */
    public static final String KEY_VALUE_TAG_PREFIX = "tag_";

    /**
     * The prefix that will be added to every {@link Span#getTimestampedAnnotations()} annotation key (the timestamp)
     * when serializing a {@link Span} to key/value format. See {@link #convertSpanToKeyValueFormat(Span)}.
     */
    public static final String KEY_VALUE_TIMESTAMPED_ANNOTATION_PREFIX = "ts_annot_";

    /**
     * Calculates and returns the JSON representation of this span instance. We build this manually ourselves to
     * avoid pulling in an extra dependency (e.g. Jackson) just for building a simple JSON string.
     *
     * <p>NOTE: You should call {@link Span#toJSON()} directly instead of this method, as that {@link Span#toJSON()}
     * instance method caches the result. This can have significant performance impact in some scenarios.
     */
    public static String convertSpanToJSON(Span span) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return The {@link Span} represented by the given JSON string, or null if a proper span could not be
     * deserialized from the given string.
     *
     * <p><b>WARNING:</b> This method assumes the JSON you're trying to deserialize originally came from {@link
     * #convertSpanToJSON(Span)}. This assumption allows it to take some shortcuts while deserializing, and allows us
     * to accomplish deserialization efficiently without needing to pull in a third-party dependency like Jackson.
     * If you try to use this method on a JSON string that didn't come from {@link #convertSpanToJSON(Span)},
     * then it will likely fail.
     */
    public static Span fromJSON(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static List<TimestampedAnnotation> convertToTimestampedAnnotationsList(List<JsonDeserializationResult> jdrList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static class JsonDeserializationResult {

        final Map<String, String> levelOneKeyValuePairs = new LinkedHashMap<>();

        final Map<String, JsonDeserializationResult> subObjects = new LinkedHashMap<>();

        final Map<String, List<JsonDeserializationResult>> arrays = new LinkedHashMap<>();

        final AtomicInteger jsonEndObjectIndex = new AtomicInteger(Integer.MAX_VALUE);
    }

    protected enum ParsingState {

        EXPECT_KEY_START_QUOTES,
        EXTRACTING_KEY,
        EXPECT_KEY_VALUE_DELIMITER_CHAR,
        // For JSON this might be quotes '"', or object-start '{', or array/list start '['
        EXPECT_VALUE_START_CHAR,
        EXTRACTING_VALUE,
        EXPECT_COMMA_BEFORE_NEW_KEY
    }

    protected static JsonDeserializationResult deserializeJsonObject(String jsonStr, int deserializationStartIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isUnescapedQuotes(char charInQuestion, int numPrecedingBackslashes) {
        if (charInQuestion != '\"') {
            // Not quotes, so can't be unescaped quotes.
            return false;
        }
        // The original character in question is a quotes. We know whether it's escaped or not by how many preceding
        //      backslashes it has.
        return (numPrecedingBackslashes % 2) == 0;
    }

    /**
     * Calculates and returns the key/value representation of this span instance. Keys are not surrounded by quotes,
     * but values are. Both keys and values are escaped via {@link #escapeJson(String)}, with keys further being
     * escaped to replace equals '=' and spaces ' ' with their escaped-unicode equivalents. Tag keys will be prefixed
     * with {@link #KEY_VALUE_TAG_PREFIX}. Timestamped annotations will be prefixed with {@link
     * #KEY_VALUE_TIMESTAMPED_ANNOTATION_PREFIX}.
     *
     * <p>NOTE: You should call {@link Span#toKeyValueString()} directly instead of this method, as that {@link
     * Span#toKeyValueString()} instance method caches the result. This can have significant performance impact in some
     * scenarios.
     */
    public static String convertSpanToKeyValueFormat(Span span) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String escapeTagKeyForKeyValueFormatSerialization(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String unescapeTagKeyForKeyValueFormatDeserialization(String escapedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return The {@link Span} represented by the given key/value string, or null if a proper span could not be
     * deserialized from the given string.
     *
     * <p><b>WARNING:</b> This method assumes the string you're trying to deserialize originally came from
     * {@link #convertSpanToKeyValueFormat(Span)}. This assumption allows it to be as fast as possible, not worry
     * about syntactically-correct-but-annoying-to-deal-with whitespace, not have to use a third party utility, etc.
     * If you try to use this method on a string that didn't come from {@link #convertSpanToKeyValueFormat(Span)},
     * then it will likely fail.
     */
    public static Span fromKeyValueString(String keyValueStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Span fromKeyValueMap(Map<String, String> map, Map<String, String> tags, List<TimestampedAnnotation> annotations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String nullSafeGetString(Map<String, String> map, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Long nullSafeGetLong(Map<String, String> map, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("SameParameterValue")
    protected static Boolean nullSafeGetBoolean(Map<String, String> map, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("SameParameterValue")
    protected static SpanPurpose nullSafeGetSpanPurpose(Map<String, String> map, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Escapes the given String using minimal JSON rules. See
     * <a href="https://tools.ietf.org/html/rfc7159#section-7">RFC 7159 Section 7</a> for full details, but in
     * particular note that we are only escaping the bare minimum required characters: quotation mark, reverse solidus
     * (backslash), and the control characters (U+0000 through U+001F).
     *
     * @param orig The original string that needs JSON escaping.
     * @return The given original string, with quotation marks, backslashes, and control characters escaped so that it
     * is ready for use as a JSON string.
     */
    public static String escapeJson(String orig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unescapes the given String using minimal JSON rules. See
     * <a href="https://tools.ietf.org/html/rfc7159#section-7">RFC 7159 Section 7</a> for full details, but in
     * particular note that we are only unescaping the bare minimum required characters: quotation mark, reverse solidus
     * (backslash), and the control characters (U+0000 through U+001F).
     *
     * <p>This effectively reverses the escaping done by {@link #escapeJson(String)}.
     *
     * <p>NOTE: This uses {@link String#replace(CharSequence, CharSequence)} to do its work, therefore it is pretty
     * slow, and should not be used for general-purpose JSON unescaping. We do an optimistic check for backslash first,
     * though, and if no backslash is found then we immediately return without doing any of the unescape logic. So for
     * the common/normal case related to {@link Span} stuff this is extremely fast (it's unusual to need unescaping for
     * anything in a normal {@link Span}). But if your {@link Span} does have data that needs unescaping, this method
     * isn't particularly great.
     *
     * <p>TODO: Maybe someday find a more efficient way to unescape? Might never be necessary - it's unlikely this
     * would be used at runtime in a way that requires blistering speed.
     *
     * @param escaped The escaped string that needs JSON unescaping.
     * @return The given original string, with quotation marks, backslashes, and control characters escaped so that it
     * is ready for use as a JSON string.
     */
    public static String unescapeJson(String escaped) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static boolean containsChar(String str, char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This JSON_ESCAPE_CHAR_MAPPINGS array was inspired by the way Jackson does escaping - see Jackson's
     * {@code CharType} class. You can index into the array using the character in question, and the result you'll
     * get back is the escaped-string that should be used in place of that character when escaping for JSON, or null
     * if the character should not be escaped.
     */
    protected static final String[] JSON_ESCAPE_CHAR_MAPPINGS;

    protected static final String ESCAPED_EQUALS_SIGN = "\\u003D";

    protected static final String ESCAPED_SPACE_CHAR = "\\u0020";

    protected static final String ESCAPED_COMMA_CHAR = "\\u002C";

    static {
        String[] jsonEscapeCharMappings = new String[128];
        // Add the control chars mappings using full unicode representation.
        char firstControlChar = '\u0000';
        char lastControlChar = '\u001F';
        for (int i = firstControlChar; i <= lastControlChar; i++) {
            // Generate the hex representation of the int value for the char (uppercased).
            String hex = Integer.toHexString(i).toUpperCase();
            // Build the unicode string to represent the char. Start with the backslash-u.
            StringBuilder sb = new StringBuilder(6);
            sb.append("\\u");
            // Pad with prepending zeros if necessary so that the hex representation is 4 characters long.
            int numPaddingNeeded = Math.max(0, (4 - hex.length()));
            for (int pad = 0; pad < numPaddingNeeded; pad++) {
                sb.append("0");
            }
            // Add the hex value.
            sb.append(hex);
            // Set the char->escaped mapping.
            jsonEscapeCharMappings[i] = sb.toString();
        }
        // Some of the JSON escapes have short versions that can be used in place of the full unicode representation.
        //      Set the mappings for those shortened escapes. Note that forward slash is an optional escape, and we
        //      don't do it. We only escape strictly-required characters.
        jsonEscapeCharMappings['"'] = "\\\"";
        jsonEscapeCharMappings['\\'] = "\\\\";
        jsonEscapeCharMappings['\b'] = "\\b";
        jsonEscapeCharMappings['\t'] = "\\t";
        jsonEscapeCharMappings['\f'] = "\\f";
        jsonEscapeCharMappings['\n'] = "\\n";
        jsonEscapeCharMappings['\r'] = "\\r";
        JSON_ESCAPE_CHAR_MAPPINGS = jsonEscapeCharMappings;
    }

    protected static String getJsonEscapedValueForChar(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static boolean needsJsonEscaping(char nextChar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
