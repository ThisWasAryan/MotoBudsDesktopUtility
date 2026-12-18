package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/util/DeflateEncoder;", "Lio/ktor/util/ContentEncoder;", "Lio/ktor/util/Encoder;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DeflateEncoder implements ContentEncoder, Encoder {
    public static final String b;
    public final /* synthetic */ EncodersJvmKt$Deflate$1 a = EncodersJvmKt.a;

    static {
        new DeflateEncoder();
        b = "deflate";
    }

    @Override // io.ktor.util.Encoder
    public final ByteReadChannel a(ByteReadChannel byteReadChannel, CoroutineContext coroutineContext) {
        byteReadChannel.getClass();
        coroutineContext.getClass();
        this.a.getClass();
        return EncodersJvmKt.b(byteReadChannel, false, coroutineContext);
    }

    @Override // io.ktor.util.Encoder
    public final ByteReadChannel b(ByteReadChannel byteReadChannel, CoroutineContext coroutineContext) {
        byteReadChannel.getClass();
        coroutineContext.getClass();
        this.a.getClass();
        return DeflaterKt.c(byteReadChannel, false, coroutineContext);
    }

    @Override // io.ktor.util.Encoder
    public final ByteWriteChannel c(ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext) {
        byteWriteChannel.getClass();
        coroutineContext.getClass();
        this.a.getClass();
        return DeflaterKt.d(byteWriteChannel, false, coroutineContext);
    }

    @Override // io.ktor.util.ContentEncoder
    public final String getName() {
        return b;
    }
}
