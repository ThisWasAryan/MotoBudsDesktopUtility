package io.ktor.utils.io.jvm.javaio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/ktor/utils/io/jvm/javaio/BlockingKt$toInputStream$1", "Ljava/io/InputStream;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BlockingKt$toInputStream$1 extends InputStream {
    public final /* synthetic */ ByteReadChannel f;

    public BlockingKt$toInputStream$1(ByteReadChannel byteReadChannel) {
        this.f = byteReadChannel;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ByteReadChannelKt.a(this.f);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws Throwable {
        bArr.getClass();
        ByteReadChannel byteReadChannel = this.f;
        if (byteReadChannel.f()) {
            return -1;
        }
        if (byteReadChannel.getB().o()) {
            BuildersKt.d(EmptyCoroutineContext.f, new BlockingKt$toInputStream$1$blockingWait$1(byteReadChannel, null));
        }
        int iE0 = byteReadChannel.getB().e0(bArr, i, Math.min(ByteReadChannelOperationsKt.g(byteReadChannel), i2) + i);
        if (iE0 >= 0) {
            return iE0;
        }
        return byteReadChannel.f() ? -1 : 0;
    }

    @Override // java.io.InputStream
    public final int read() throws Throwable {
        ByteReadChannel byteReadChannel = this.f;
        if (byteReadChannel.f()) {
            return -1;
        }
        if (byteReadChannel.getB().o()) {
            BuildersKt.d(EmptyCoroutineContext.f, new BlockingKt$toInputStream$1$blockingWait$1(byteReadChannel, null));
        }
        if (byteReadChannel.f()) {
            return -1;
        }
        return byteReadChannel.getB().readByte() & 255;
    }
}
