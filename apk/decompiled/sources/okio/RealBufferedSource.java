package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import defpackage.wa;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/RealBufferedSource;", "Lokio/BufferedSource;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealBufferedSource implements BufferedSource {
    public final Source f;
    public final Buffer g;
    public boolean h;

    public RealBufferedSource(Source source) {
        source.getClass();
        this.f = source;
        this.g = new Buffer();
    }

    @Override // okio.BufferedSource
    public final ByteString I(long j) throws EOFException {
        z(j);
        return this.g.I(j);
    }

    @Override // okio.BufferedSource
    public final boolean P0(long j, ByteString byteString) {
        long j2;
        boolean z;
        boolean z2;
        long j3;
        byteString.getClass();
        int iD = byteString.d();
        if (this.h) {
            j.m("closed");
            return false;
        }
        if (iD >= 0) {
            long j4 = 0;
            if (j >= 0 && iD <= byteString.d()) {
                if (iD == 0) {
                    return true;
                }
                long j5 = 1;
                long j6 = j + 1;
                byteString.getClass();
                long j7 = iD;
                SegmentedByteString.b(byteString.d(), 0L, j7);
                long j8 = -1;
                if (!this.h) {
                    long jMax = j;
                    loop0: while (true) {
                        Buffer buffer = this.g;
                        long jA = okio.internal.Buffer.a(buffer, byteString, jMax, j6, iD);
                        if (jA == j8) {
                            z = false;
                            z2 = true;
                            long j9 = buffer.g;
                            j2 = j8;
                            long j10 = (j9 - j7) + j5;
                            if (j10 < j6) {
                                if (j9 < j6) {
                                    j3 = j6;
                                } else {
                                    int iMax = (int) Math.max(j5, (j9 - j6) + j5);
                                    int iMin = ((int) Math.min(j7, (buffer.g - jMax) + j5)) - 1;
                                    if (iMax <= iMin) {
                                        while (true) {
                                            j3 = j6;
                                            if (!buffer.s(iMin, buffer.g - ((long) iMin), byteString)) {
                                                if (iMin != iMax) {
                                                    iMin--;
                                                    j6 = j3;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (this.f.p1(buffer, 8192L) != j2) {
                                    jMax = Math.max(jMax, j10);
                                    j6 = j3;
                                    j8 = j2;
                                    j5 = 1;
                                }
                            }
                            j4 = j2;
                            break loop0;
                        }
                        j2 = j8;
                        j4 = jA;
                        z = false;
                        z2 = true;
                        break;
                    }
                }
                j2 = -1;
                z = false;
                z2 = true;
                j.m("closed");
                return j4 != j2 ? z2 : z;
            }
        }
        return false;
    }

    @Override // okio.BufferedSource
    public final String R0(Charset charset) {
        charset.getClass();
        Source source = this.f;
        Buffer buffer = this.g;
        buffer.Y0(source);
        return buffer.O(buffer.g, charset);
    }

    @Override // okio.BufferedSource
    public final long R1() throws EOFException {
        Buffer buffer;
        z(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zT = t(i2);
            buffer = this.g;
            if (!zT) {
                break;
            }
            byte bF = buffer.f(i);
            if ((bF < 48 || bF > 57) && ((bF < 97 || bF > 102) && (bF < 65 || bF > 70))) {
                if (i != 0) {
                    break;
                }
                CharsKt.b(16);
                String string = Integer.toString(bF, 16);
                string.getClass();
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i = i2;
        }
        return buffer.R1();
    }

    @Override // okio.BufferedSource
    public final InputStream T1() {
        return new RealBufferedSource$inputStream$1(this);
    }

    @Override // okio.BufferedSource
    public final int U1(Options options) {
        Buffer buffer;
        options.getClass();
        if (this.h) {
            j.m("closed");
            return 0;
        }
        do {
            buffer = this.g;
            int iD = okio.internal.Buffer.d(buffer, options, true);
            if (iD != -2) {
                if (iD == -1) {
                    break;
                }
                buffer.skip(options.f[iD].d());
                return iD;
            }
        } while (this.f.p1(buffer, 8192L) != -1);
        return -1;
    }

    public final long a(ByteString byteString) {
        byteString.getClass();
        long jMax = 0;
        if (this.h) {
            j.m("closed");
            return 0L;
        }
        while (true) {
            Buffer buffer = this.g;
            long jI = buffer.i(jMax, byteString);
            if (jI != -1) {
                return jI;
            }
            long j = buffer.g;
            if (this.f.p1(buffer, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j);
        }
    }

    public final int c() throws EOFException {
        z(4L);
        return SegmentedByteString.c(this.g.readInt());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.f.close();
        this.g.a();
    }

    public final long d() throws EOFException {
        z(8L);
        long j = this.g.readLong();
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    public final short e() throws EOFException {
        z(2L);
        return this.g.M();
    }

    public final String f(long j) throws EOFException {
        z(j);
        return this.g.O(j, Charsets.a);
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Buffer getG() {
        return this.g;
    }

    @Override // okio.BufferedSource
    public final String h1() {
        return u0(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.h;
    }

    @Override // okio.BufferedSource
    public final void m0(Buffer buffer, long j) throws EOFException {
        Buffer buffer2 = this.g;
        try {
            z(j);
            buffer2.m0(buffer, j);
        } catch (EOFException e) {
            buffer.Y0(buffer2);
            throw e;
        }
    }

    @Override // okio.BufferedSource
    public final boolean o() {
        if (this.h) {
            j.m("closed");
            return false;
        }
        Buffer buffer = this.g;
        return buffer.o() && this.f.p1(buffer, 8192L) == -1;
    }

    @Override // okio.BufferedSource
    public final long o0(byte b, long j, long j2) {
        if (this.h) {
            j.m("closed");
            return 0L;
        }
        if (0 > j || j > j2) {
            StringBuilder sbI = wa.i(j, "fromIndex=", " toIndex=");
            sbI.append(j2);
            throw new IllegalArgumentException(sbI.toString().toString());
        }
        long jMax = j;
        while (jMax < j2) {
            Buffer buffer = this.g;
            byte b2 = b;
            long j3 = j2;
            long jO0 = buffer.o0(b2, jMax, j3);
            if (jO0 != -1) {
                return jO0;
            }
            long j4 = buffer.g;
            if (j4 >= j3 || this.f.p1(buffer, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // okio.Source
    public final long p1(Buffer buffer, long j) {
        buffer.getClass();
        if (j < 0) {
            j.v(e3.f(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.h) {
            j.m("closed");
            return 0L;
        }
        Buffer buffer2 = this.g;
        if (buffer2.g == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.f.p1(buffer2, 8192L) == -1) {
                return -1L;
            }
        }
        return buffer2.p1(buffer, Math.min(j, buffer2.g));
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: q */
    public final Timeout getG() {
        return this.f.getG();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        Buffer buffer = this.g;
        if (buffer.g == 0 && this.f.p1(buffer, 8192L) == -1) {
            return -1;
        }
        return buffer.read(byteBuffer);
    }

    @Override // okio.BufferedSource
    public final byte readByte() throws EOFException {
        z(1L);
        return this.g.readByte();
    }

    @Override // okio.BufferedSource
    public final void readFully(byte[] bArr) throws EOFException {
        Buffer buffer = this.g;
        bArr.getClass();
        try {
            z(bArr.length);
            buffer.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = buffer.g;
                if (j <= 0) {
                    throw e;
                }
                int i2 = buffer.read(bArr, i, (int) j);
                if (i2 == -1) {
                    h9.q();
                    return;
                }
                i += i2;
            }
        }
    }

    @Override // okio.BufferedSource
    public final int readInt() throws EOFException {
        z(4L);
        return this.g.readInt();
    }

    @Override // okio.BufferedSource
    public final long readLong() throws EOFException {
        z(8L);
        return this.g.readLong();
    }

    @Override // okio.BufferedSource
    public final short readShort() throws EOFException {
        z(2L);
        return this.g.readShort();
    }

    @Override // okio.BufferedSource
    public final void skip(long j) throws EOFException {
        if (this.h) {
            j.m("closed");
            return;
        }
        while (j > 0) {
            Buffer buffer = this.g;
            if (buffer.g == 0 && this.f.p1(buffer, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, buffer.g);
            buffer.skip(jMin);
            j -= jMin;
        }
    }

    @Override // okio.BufferedSource
    public final boolean t(long j) {
        Buffer buffer;
        if (j < 0) {
            j.v(e3.f(j, "byteCount < 0: "));
            return false;
        }
        if (this.h) {
            j.m("closed");
            return false;
        }
        do {
            buffer = this.g;
            if (buffer.g >= j) {
                return true;
            }
        } while (this.f.p1(buffer, 8192L) != -1);
        return false;
    }

    public final String toString() {
        return "buffer(" + this.f + ')';
    }

    @Override // okio.BufferedSource
    public final String u0(long j) throws EOFException {
        if (j < 0) {
            j.v(e3.f(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jO0 = o0((byte) 10, 0L, j2);
        Buffer buffer = this.g;
        if (jO0 != -1) {
            return okio.internal.Buffer.c(buffer, jO0);
        }
        if (j2 < Long.MAX_VALUE && t(j2) && buffer.f(j2 - 1) == 13 && t(j2 + 1) && buffer.f(j2) == 10) {
            return okio.internal.Buffer.c(buffer, j2);
        }
        Buffer buffer2 = new Buffer();
        buffer.d(buffer2, 0L, Math.min(32L, buffer.g));
        throw new EOFException("\\n not found: limit=" + Math.min(buffer.g, j) + " content=" + buffer2.I(buffer2.g).e() + (char) 8230);
    }

    @Override // okio.BufferedSource
    public final long u1(Sink sink) {
        Buffer buffer;
        long j = 0;
        while (true) {
            Source source = this.f;
            buffer = this.g;
            if (source.p1(buffer, 8192L) == -1) {
                break;
            }
            long jC = buffer.c();
            if (jC > 0) {
                j += jC;
                sink.X0(buffer, jC);
            }
        }
        long j2 = buffer.g;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        sink.X0(buffer, j2);
        return j3;
    }

    @Override // okio.BufferedSource
    public final void z(long j) throws EOFException {
        if (!t(j)) {
            throw new EOFException();
        }
    }
}
