package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.sse.ServerSentEvent;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/sse/BodyBuffer;", "", "Events", "Lines", "Empty", "Lio/ktor/client/plugins/sse/BodyBuffer$Empty;", "Lio/ktor/client/plugins/sse/BodyBuffer$Events;", "Lio/ktor/client/plugins/sse/BodyBuffer$Lines;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface BodyBuffer {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/BodyBuffer$Empty;", "Lio/ktor/client/plugins/sse/BodyBuffer;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Empty implements BodyBuffer {
        public static final Empty a = new Empty();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/BodyBuffer$Events;", "Lio/ktor/client/plugins/sse/BodyBuffer;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Events implements BodyBuffer {
        public final int a;
        public final ArrayDeque b = new ArrayDeque();

        public Events(int i) {
            this.a = i;
        }

        @Override // io.ktor.client.plugins.sse.BodyBuffer
        public final void b(ServerSentEvent serverSentEvent) {
            ArrayDeque arrayDeque = this.b;
            if (arrayDeque.h == this.a) {
                arrayDeque.removeFirst();
            }
            arrayDeque.addLast(serverSentEvent);
        }

        @Override // io.ktor.client.plugins.sse.BodyBuffer
        public final byte[] c() {
            return StringsKt.s(CollectionsKt.D(this.b, "\r\n", null, null, null, 62));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/BodyBuffer$Lines;", "Lio/ktor/client/plugins/sse/BodyBuffer;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Lines implements BodyBuffer {
        public final int a;
        public final ArrayDeque b = new ArrayDeque();

        public Lines(int i) {
            this.a = i;
        }

        @Override // io.ktor.client.plugins.sse.BodyBuffer
        public final void a(String str) {
            ArrayDeque arrayDeque = this.b;
            if (arrayDeque.h == this.a) {
                arrayDeque.removeFirst();
            }
            arrayDeque.addLast(str);
        }

        @Override // io.ktor.client.plugins.sse.BodyBuffer
        public final byte[] c() {
            return StringsKt.s(CollectionsKt.D(this.b, "\r\n", null, null, null, 62));
        }
    }

    default byte[] c() {
        return SSEBufferPolicyKt.a;
    }

    default void a(String str) {
    }

    default void b(ServerSentEvent serverSentEvent) {
    }
}
