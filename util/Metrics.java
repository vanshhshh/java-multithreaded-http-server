package util;

import java.util.concurrent.atomic.AtomicLong;

public class Metrics {
    private static final AtomicLong requestCount = new AtomicLong(0);

    public static void incrementRequests() {
        requestCount.incrementAndGet();
    }

    public static long getRequests() {
        return requestCount.get();
    }
}
