package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002\u0082\u0001\u0002\u0003\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lokio/BufferedSource;", "Lokio/Source;", "Ljava/nio/channels/ReadableByteChannel;", "Lokio/Buffer;", "Lokio/RealBufferedSource;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public interface BufferedSource extends Source, ReadableByteChannel {
    ByteString I(long j);

    boolean P0(long j, ByteString byteString);

    String R0(Charset charset);

    long R1();

    InputStream T1();

    int U1(Options options);

    /* JADX INFO: renamed from: h */
    Buffer getG();

    String h1();

    void m0(Buffer buffer, long j);

    boolean o();

    long o0(byte b, long j, long j2);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j);

    boolean t(long j);

    String u0(long j);

    long u1(Sink sink);

    void z(long j);
}
