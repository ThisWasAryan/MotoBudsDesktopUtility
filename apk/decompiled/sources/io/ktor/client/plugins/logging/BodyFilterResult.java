package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlinx.io.Buffer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0003\u0006\u0007\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/logging/BodyFilterResult;", "", "Empty", "Skip", "Content", "BufferContent", "Lio/ktor/client/plugins/logging/BodyFilterResult$Content;", "Lio/ktor/client/plugins/logging/BodyFilterResult$Empty;", "Lio/ktor/client/plugins/logging/BodyFilterResult$Skip;", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface BodyFilterResult {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/logging/BodyFilterResult$BufferContent;", "Lio/ktor/client/plugins/logging/BodyFilterResult$Content;", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class BufferContent implements Content {
        public final Buffer a;
        public final Charset b;
        public final long c;

        public BufferContent(Buffer buffer, Charset charset) {
            long j = buffer.h;
            buffer.getClass();
            charset.getClass();
            this.a = buffer;
            this.b = charset;
            this.c = j;
        }

        @Override // io.ktor.client.plugins.logging.BodyFilterResult
        public final Long a() {
            return Long.valueOf(this.c);
        }

        @Override // io.ktor.client.plugins.logging.BodyFilterResult.Content
        public final String read() {
            return StringsKt.a(this.a, this.b, 2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/logging/BodyFilterResult$Content;", "Lio/ktor/client/plugins/logging/BodyFilterResult;", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public interface Content extends BodyFilterResult {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class DefaultImpls {
        }

        String read();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/logging/BodyFilterResult$Empty;", "Lio/ktor/client/plugins/logging/BodyFilterResult;", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Empty implements BodyFilterResult {
        public static final Empty a = new Empty();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/logging/BodyFilterResult$Skip;", "Lio/ktor/client/plugins/logging/BodyFilterResult;", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Skip implements BodyFilterResult {
        public final String a;
        public final Long b;

        public Skip(String str, Long l) {
            this.a = str;
            this.b = l;
        }

        @Override // io.ktor.client.plugins.logging.BodyFilterResult
        public final Long a() {
            throw null;
        }
    }

    default Long a() {
        return null;
    }
}
