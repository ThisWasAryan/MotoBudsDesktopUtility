package io.ktor.client.engine.okhttp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.p4;
import defpackage.y5;
import io.ktor.client.call.UnsupportedContentTypeException;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlinx.coroutines.GlobalScope;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal._UtilCommonKt;
import okio.BufferedSink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-okhttp"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OkHttpEngineKt {
    public static final RequestBody a(final OutgoingContent outgoingContent, final CoroutineContext coroutineContext, OkHttpConfig okHttpConfig) {
        outgoingContent.getClass();
        coroutineContext.getClass();
        okHttpConfig.getClass();
        final MediaType mediaTypeA = null;
        if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
            final byte[] c = ((OutgoingContent.ByteArrayContent) outgoingContent).getC();
            int i = RequestBody.a;
            Regex regex = MediaType.c;
            try {
                mediaTypeA = MediaType.Companion.a(String.valueOf(outgoingContent.getB()));
            } catch (IllegalArgumentException unused) {
            }
            final int length = c.length;
            _UtilCommonKt.a(c.length, 0L, length);
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$3
                @Override // okhttp3.RequestBody
                public final long a() {
                    return length;
                }

                @Override // okhttp3.RequestBody
                /* JADX INFO: renamed from: b, reason: from getter */
                public final MediaType getB() {
                    return mediaTypeA;
                }

                @Override // okhttp3.RequestBody
                public final void e(BufferedSink bufferedSink) {
                    bufferedSink.I0(length, c);
                }
            };
        }
        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
            return new StreamRequestBody(coroutineContext, outgoingContent.getC(), new p4(outgoingContent, 2));
        }
        if (outgoingContent instanceof OutgoingContent.WriteChannelContent) {
            return new StreamRequestBody(coroutineContext, outgoingContent.getC(), new Function0() { // from class: io.ktor.client.engine.okhttp.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ByteWriteChannelOperationsKt.k(GlobalScope.f, coroutineContext, new OkHttpEngineKt$convertToOkHttpBody$3$1(outgoingContent, null), 2).a;
                }
            });
        }
        if (outgoingContent instanceof OutgoingContent.NoContent) {
            int i2 = RequestBody.a;
            final int i3 = 0;
            final byte[] bArr = new byte[0];
            _UtilCommonKt.a(0L, 0L, 0L);
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$3
                @Override // okhttp3.RequestBody
                public final long a() {
                    return i3;
                }

                @Override // okhttp3.RequestBody
                /* JADX INFO: renamed from: b, reason: from getter */
                public final MediaType getB() {
                    return mediaTypeA;
                }

                @Override // okhttp3.RequestBody
                public final void e(BufferedSink bufferedSink) {
                    bufferedSink.I0(i3, bArr);
                }
            };
        }
        if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
            return a(((OutgoingContent.ContentWrapper) outgoingContent).a, coroutineContext, okHttpConfig);
        }
        if (outgoingContent instanceof OutgoingContent.ProtocolUpgrade) {
            throw new UnsupportedContentTypeException(outgoingContent);
        }
        y5.d();
        return null;
    }
}
