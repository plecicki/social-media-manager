package com.socialmedia.common.logging;

/**
 * Stałe używane przez infrastrukturę correlation ID w całym systemie.
 * Jedno źródło prawdy dla klucza MDC, nagłówka HTTP i nagłówka Kafki.
 */
public final class CorrelationId {

    public static final String MDC_KEY = "correlationId";
    public static final String HTTP_HEADER = "X-Correlation-Id";
    public static final String KAFKA_HEADER = "correlationId";

    private CorrelationId() {
    }
}
