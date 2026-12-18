package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.core.ByteReadPacketKt;
import java.io.EOFException;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/ktor/util/InputJvmKt$asStream$1", "Ljava/io/InputStream;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class InputJvmKt$asStream$1 extends InputStream {
    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        throw null;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws EOFException {
        ByteReadPacketKt.a(null, j);
        throw null;
    }

    @Override // java.io.InputStream
    public final int read() {
        throw null;
    }
}
