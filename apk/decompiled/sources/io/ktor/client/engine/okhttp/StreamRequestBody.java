package io.ktor.client.engine.okhttp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.jvm.javaio.BlockingKt$toInputStream$1;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/engine/okhttp/StreamRequestBody;", "Lokhttp3/RequestBody;", "ktor-client-okhttp"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class StreamRequestBody extends RequestBody {
    public final CoroutineContext b;
    public final Long c;
    public final Function0 d;

    public StreamRequestBody(CoroutineContext coroutineContext, Long l, Function0 function0) {
        coroutineContext.getClass();
        this.b = coroutineContext;
        this.c = l;
        this.d = function0;
    }

    @Override // okhttp3.RequestBody
    public final long a() {
        Long l = this.c;
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: b */
    public final MediaType getB() {
        return null;
    }

    @Override // okhttp3.RequestBody
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // okhttp3.RequestBody
    public final void e(BufferedSink bufferedSink) throws IOException {
        ?? r5;
        try {
            ByteReadChannel byteReadChannel = (ByteReadChannel) this.d.invoke();
            byteReadChannel.getClass();
            Source sourceF = Okio.f(new BlockingKt$toInputStream$1(byteReadChannel));
            Long th = null;
            try {
                Long lValueOf = Long.valueOf(bufferedSink.Y0(sourceF));
                try {
                    sourceF.close();
                } catch (Throwable th2) {
                    th = th2;
                }
                Long l = th;
                th = lValueOf;
                r5 = l;
            } catch (Throwable th3) {
                try {
                    sourceF.close();
                    r5 = th3;
                } catch (Throwable th4) {
                    ExceptionsKt.a(th3, th4);
                    r5 = th3;
                }
            }
            if (r5 != 0) {
                throw r5;
            }
            th.getClass();
        } catch (IOException e) {
            throw e;
        } catch (Throwable th5) {
            throw new StreamAdapterIOException(th5);
        }
    }
}
