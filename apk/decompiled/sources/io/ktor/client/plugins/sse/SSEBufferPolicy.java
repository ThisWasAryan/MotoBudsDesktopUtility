package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/sse/SSEBufferPolicy;", "", "Off", "LastEvents", "LastLines", "LastEvent", "All", "Lio/ktor/client/plugins/sse/SSEBufferPolicy$All;", "Lio/ktor/client/plugins/sse/SSEBufferPolicy$LastEvent;", "Lio/ktor/client/plugins/sse/SSEBufferPolicy$LastEvents;", "Lio/ktor/client/plugins/sse/SSEBufferPolicy$LastLines;", "Lio/ktor/client/plugins/sse/SSEBufferPolicy$Off;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface SSEBufferPolicy {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/SSEBufferPolicy$All;", "Lio/ktor/client/plugins/sse/SSEBufferPolicy;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class All implements SSEBufferPolicy {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof All);
        }

        public final int hashCode() {
            return 1036633514;
        }

        public final String toString() {
            return "All";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/SSEBufferPolicy$LastEvent;", "Lio/ktor/client/plugins/sse/SSEBufferPolicy;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class LastEvent implements SSEBufferPolicy {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LastEvent);
        }

        public final int hashCode() {
            return 1946844909;
        }

        public final String toString() {
            return "LastEvent";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/SSEBufferPolicy$LastEvents;", "Lio/ktor/client/plugins/sse/SSEBufferPolicy;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final /* data */ class LastEvents implements SSEBufferPolicy {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LastEvents);
        }

        public final int hashCode() {
            return Integer.hashCode(0);
        }

        public final String toString() {
            return "LastEvents(count=0)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/SSEBufferPolicy$LastLines;", "Lio/ktor/client/plugins/sse/SSEBufferPolicy;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final /* data */ class LastLines implements SSEBufferPolicy {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LastLines);
        }

        public final int hashCode() {
            return Integer.hashCode(0);
        }

        public final String toString() {
            return "LastLines(count=0)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/SSEBufferPolicy$Off;", "Lio/ktor/client/plugins/sse/SSEBufferPolicy;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class Off implements SSEBufferPolicy {
        public static final Off a = new Off();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Off);
        }

        public final int hashCode() {
            return 1036646776;
        }

        public final String toString() {
            return "Off";
        }
    }
}
