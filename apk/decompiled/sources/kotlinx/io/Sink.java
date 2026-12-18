package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lkotlinx/io/Sink;", "Lkotlinx/io/RawSink;", "Lkotlinx/io/Buffer;", "Lkotlinx/io/RealSink;", "kotlinx-io-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface Sink extends RawSink {
    long J0(RawSource rawSource);

    void P(short s);

    void e1();

    Buffer h();

    void i0(byte b);

    void j0(Source source, long j);

    void write(byte[] bArr, int i, int i2);

    void writeInt(int i);

    void writeLong(long j);
}
