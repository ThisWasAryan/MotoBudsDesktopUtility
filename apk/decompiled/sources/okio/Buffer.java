package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Lokio/Buffer;", "Lokio/BufferedSource;", "Lokio/BufferedSink;", "", "Ljava/nio/channels/ByteChannel;", "UnsafeCursor", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
    public Segment f;
    public long g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/Buffer$UnsafeCursor;", "Ljava/io/Closeable;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class UnsafeCursor implements Closeable {
        public Buffer f;
        public boolean g;
        public Segment h;
        public byte[] j;
        public long i = -1;
        public int k = -1;
        public int l = -1;

        public final void a(long j) {
            Buffer buffer = this.f;
            if (buffer == null) {
                j.m("not attached to a buffer");
                return;
            }
            if (!this.g) {
                j.m("resizeBuffer() only permitted for read/write buffers");
                return;
            }
            long j2 = buffer.g;
            if (j <= j2) {
                if (j < 0) {
                    j.v(e3.f(j, "newSize < 0: "));
                    return;
                }
                long j3 = j2 - j;
                while (j3 > 0) {
                    Segment segment = buffer.f;
                    segment.getClass();
                    Segment segment2 = segment.g;
                    segment2.getClass();
                    int i = segment2.c;
                    long j4 = i - segment2.b;
                    if (j4 > j3) {
                        segment2.c = i - ((int) j3);
                        break;
                    } else {
                        buffer.f = segment2.a();
                        SegmentPool.a(segment2);
                        j3 -= j4;
                    }
                }
                this.h = null;
                this.i = j;
                this.j = null;
                this.k = -1;
                this.l = -1;
            } else if (j > j2) {
                long j5 = j - j2;
                int i2 = 1;
                boolean z = true;
                for (long j6 = 0; j5 > j6; j6 = 0) {
                    Segment segmentB0 = buffer.b0(i2);
                    int iMin = (int) Math.min(j5, 8192 - segmentB0.c);
                    int i3 = segmentB0.c + iMin;
                    segmentB0.c = i3;
                    j5 -= (long) iMin;
                    if (z) {
                        this.h = segmentB0;
                        this.i = j2;
                        this.j = segmentB0.a;
                        this.k = i3 - iMin;
                        this.l = i3;
                        z = false;
                    }
                    i2 = 1;
                }
            }
            buffer.g = j;
        }

        public final int c(long j) {
            Buffer buffer = this.f;
            if (buffer == null) {
                j.m("not attached to a buffer");
                return 0;
            }
            if (j >= -1) {
                long j2 = buffer.g;
                if (j <= j2) {
                    if (j == -1 || j == j2) {
                        this.h = null;
                        this.i = j;
                        this.j = null;
                        this.k = -1;
                        this.l = -1;
                        return -1;
                    }
                    Segment segment = buffer.f;
                    Segment segment2 = this.h;
                    long j3 = 0;
                    if (segment2 != null) {
                        long j4 = this.i - ((long) (this.k - segment2.b));
                        if (j4 > j) {
                            segment2 = segment;
                            segment = segment2;
                            j2 = j4;
                        } else {
                            j3 = j4;
                        }
                    } else {
                        segment2 = segment;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            segment2.getClass();
                            long j5 = ((long) (segment2.c - segment2.b)) + j3;
                            if (j < j5) {
                                break;
                            }
                            segment2 = segment2.f;
                            j3 = j5;
                        }
                    } else {
                        while (j2 > j) {
                            segment.getClass();
                            segment = segment.g;
                            segment.getClass();
                            j2 -= (long) (segment.c - segment.b);
                        }
                        segment2 = segment;
                        j3 = j2;
                    }
                    if (this.g) {
                        segment2.getClass();
                        if (segment2.d) {
                            byte[] bArr = segment2.a;
                            Segment segment3 = new Segment(Arrays.copyOf(bArr, bArr.length), segment2.b, segment2.c, false, true);
                            if (buffer.f == segment2) {
                                buffer.f = segment3;
                            }
                            segment2.b(segment3);
                            Segment segment4 = segment3.g;
                            segment4.getClass();
                            segment4.a();
                            segment2 = segment3;
                        }
                    }
                    this.h = segment2;
                    this.i = j;
                    segment2.getClass();
                    this.j = segment2.a;
                    int i = segment2.b + ((int) (j - j3));
                    this.k = i;
                    int i2 = segment2.c;
                    this.l = i2;
                    return i2 - i;
                }
            }
            StringBuilder sbI = wa.i(j, "offset=", " > size=");
            sbI.append(buffer.g);
            throw new ArrayIndexOutOfBoundsException(sbI.toString());
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f == null) {
                j.m("not attached to a buffer");
                return;
            }
            this.f = null;
            this.h = null;
            this.i = -1L;
            this.j = null;
            this.k = -1;
            this.l = -1;
        }
    }

    public final void E0(String str) {
        str.getClass();
        G0(str, 0, str.length());
    }

    public final void F(UnsafeCursor unsafeCursor) {
        unsafeCursor.getClass();
        byte[] bArr = okio.internal.Buffer.a;
        if (unsafeCursor.f != null) {
            j.m("already attached to a buffer");
        } else {
            unsafeCursor.f = this;
            unsafeCursor.g = true;
        }
    }

    public final byte[] G(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            j.v(e3.f(j, "byteCount: "));
            return null;
        }
        if (this.g < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    public final void G0(String str, int i, int i2) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            j.v(wa.e(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            j.v(e3.e(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            j.h(str.length(), e3.p("endIndex > string.length: ", i2, " > "));
            return;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                Segment segmentB0 = b0(1);
                byte[] bArr = segmentB0.a;
                int i3 = segmentB0.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = segmentB0.c;
                int i6 = (i3 + i) - i5;
                segmentB0.c = i5 + i6;
                this.g += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    Segment segmentB1 = b0(2);
                    byte[] bArr2 = segmentB1.a;
                    int i7 = segmentB1.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    segmentB1.c = i7 + 2;
                    this.g += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    Segment segmentB2 = b0(3);
                    byte[] bArr3 = segmentB2.a;
                    int i8 = segmentB2.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    segmentB2.c = i8 + 3;
                    this.g += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        l0(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        Segment segmentB3 = b0(4);
                        byte[] bArr4 = segmentB3.a;
                        int i11 = segmentB3.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        segmentB3.c = i11 + 4;
                        this.g += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    @Override // okio.BufferedSource
    public final ByteString I(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            j.v(e3.f(j, "byteCount: "));
            return null;
        }
        if (this.g < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new ByteString(G(j));
        }
        ByteString byteStringA0 = a0((int) j);
        skip(j);
        return byteStringA0;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink I0(int i, byte[] bArr) {
        write(bArr, 0, i);
        return this;
    }

    public final void K0(int i) {
        if (i < 128) {
            l0(i);
            return;
        }
        if (i < 2048) {
            Segment segmentB0 = b0(2);
            byte[] bArr = segmentB0.a;
            int i2 = segmentB0.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            segmentB0.c = i2 + 2;
            this.g += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            l0(63);
            return;
        }
        if (i < 65536) {
            Segment segmentB1 = b0(3);
            byte[] bArr2 = segmentB1.a;
            int i3 = segmentB1.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            segmentB1.c = i3 + 3;
            this.g += 3;
            return;
        }
        if (i > 1114111) {
            j.x("Unexpected code point: 0x".concat(SegmentedByteString.e(i)));
            return;
        }
        Segment segmentB2 = b0(4);
        byte[] bArr3 = segmentB2.a;
        int i4 = segmentB2.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        segmentB2.c = i4 + 4;
        this.g += 4;
    }

    public final short M() throws EOFException {
        short s = readShort();
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink M0(String str) {
        E0(str);
        return this;
    }

    public final String O(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            j.v(e3.f(j, "byteCount: "));
            return null;
        }
        if (this.g < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        Segment segment = this.f;
        segment.getClass();
        int i = segment.b;
        if (((long) i) + j > segment.c) {
            return new String(G(j), charset);
        }
        int i2 = (int) j;
        String str = new String(segment.a, i, i2, charset);
        int i3 = segment.b + i2;
        segment.b = i3;
        this.g -= j;
        if (i3 == segment.c) {
            this.f = segment.a();
            SegmentPool.a(segment);
        }
        return str;
    }

    @Override // okio.BufferedSource
    public final boolean P0(long j, ByteString byteString) {
        byteString.getClass();
        return s(byteString.d(), j, byteString);
    }

    @Override // okio.BufferedSink
    public final OutputStream P1() {
        return new OutputStream() { // from class: okio.Buffer$outputStream$1
            public final String toString() {
                return this.f + ".outputStream()";
            }

            @Override // java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) {
                bArr.getClass();
                this.f.write(bArr, i, i2);
            }

            @Override // java.io.OutputStream
            public final void write(int i) {
                this.f.l0(i);
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public final void flush() {
            }
        };
    }

    public final String R() {
        return O(this.g, Charsets.a);
    }

    @Override // okio.BufferedSource
    public final String R0(Charset charset) {
        charset.getClass();
        return O(this.g, charset);
    }

    @Override // okio.BufferedSource
    public final long R1() throws EOFException {
        int i;
        if (this.g == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            Segment segment = this.f;
            segment.getClass();
            byte[] bArr = segment.a;
            int i3 = segment.b;
            int i4 = segment.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(SegmentedByteString.d(b)));
                        }
                        z = true;
                        break;
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    Buffer buffer = new Buffer();
                    buffer.r0(j);
                    buffer.l0(b);
                    throw new NumberFormatException("Number too large: ".concat(buffer.R()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.f = segment.a();
                SegmentPool.a(segment);
            } else {
                segment.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.f != null);
        this.g -= (long) i2;
        return j;
    }

    public final ByteString T() {
        long j = this.g;
        if (j <= 2147483647L) {
            return a0((int) j);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.g).toString());
    }

    @Override // okio.BufferedSource
    public final InputStream T1() {
        return new InputStream() { // from class: okio.Buffer$inputStream$1
            @Override // java.io.InputStream
            public final int available() {
                return (int) Math.min(this.f.g, 2147483647L);
            }

            @Override // java.io.InputStream
            public final int read() {
                Buffer buffer = this.f;
                if (buffer.g > 0) {
                    return buffer.readByte() & 255;
                }
                return -1;
            }

            public final String toString() {
                return this.f + ".inputStream()";
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) {
                bArr.getClass();
                return this.f.read(bArr, i, i2);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        };
    }

    @Override // okio.BufferedSource
    public final int U1(Options options) throws EOFException {
        options.getClass();
        int iD = okio.internal.Buffer.d(this, options, false);
        if (iD == -1) {
            return -1;
        }
        skip(options.f[iD].d());
        return iD;
    }

    @Override // okio.Sink
    public final void X0(Buffer buffer, long j) {
        Segment segmentB;
        buffer.getClass();
        if (buffer == this) {
            j.x("source == this");
            return;
        }
        SegmentedByteString.b(buffer.g, 0L, j);
        while (j > 0) {
            Segment segment = buffer.f;
            segment.getClass();
            int i = segment.c;
            Segment segment2 = buffer.f;
            segment2.getClass();
            long j2 = i - segment2.b;
            int i2 = 0;
            if (j < j2) {
                Segment segment3 = this.f;
                Segment segment4 = segment3 != null ? segment3.g : null;
                if (segment4 != null && segment4.e) {
                    if ((((long) segment4.c) + j) - ((long) (segment4.d ? 0 : segment4.b)) <= 8192) {
                        Segment segment5 = buffer.f;
                        segment5.getClass();
                        segment5.d(segment4, (int) j);
                        buffer.g -= j;
                        this.g += j;
                        return;
                    }
                }
                Segment segment6 = buffer.f;
                segment6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > segment6.c - segment6.b) {
                    j.x("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    segmentB = segment6.c();
                } else {
                    segmentB = SegmentPool.b();
                    byte[] bArr = segment6.a;
                    byte[] bArr2 = segmentB.a;
                    int i4 = segment6.b;
                    ArraysKt.q(bArr, bArr2, 0, i4, i4 + i3, 2);
                }
                segmentB.c = segmentB.b + i3;
                segment6.b += i3;
                Segment segment7 = segment6.g;
                segment7.getClass();
                segment7.b(segmentB);
                buffer.f = segmentB;
            }
            Segment segment8 = buffer.f;
            segment8.getClass();
            long j3 = segment8.c - segment8.b;
            buffer.f = segment8.a();
            Segment segment9 = this.f;
            if (segment9 == null) {
                this.f = segment8;
                segment8.g = segment8;
                segment8.f = segment8;
            } else {
                Segment segment10 = segment9.g;
                segment10.getClass();
                segment10.b(segment8);
                Segment segment11 = segment8.g;
                if (segment11 == segment8) {
                    j.m("cannot compact");
                    return;
                }
                segment11.getClass();
                if (segment11.e) {
                    int i5 = segment8.c - segment8.b;
                    Segment segment12 = segment8.g;
                    segment12.getClass();
                    int i6 = 8192 - segment12.c;
                    Segment segment13 = segment8.g;
                    segment13.getClass();
                    if (!segment13.d) {
                        Segment segment14 = segment8.g;
                        segment14.getClass();
                        i2 = segment14.b;
                    }
                    if (i5 <= i6 + i2) {
                        Segment segment15 = segment8.g;
                        segment15.getClass();
                        segment8.d(segment15, i5);
                        segment8.a();
                        SegmentPool.a(segment8);
                    }
                }
            }
            buffer.g -= j3;
            this.g += j3;
            j -= j3;
        }
    }

    @Override // okio.BufferedSink
    public final long Y0(Source source) {
        source.getClass();
        long j = 0;
        while (true) {
            long jP1 = source.p1(this, 8192L);
            if (jP1 == -1) {
                return j;
            }
            j += jP1;
        }
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink Z0(long j) {
        r0(j);
        return this;
    }

    public final void a() throws EOFException {
        skip(this.g);
    }

    public final ByteString a0(int i) {
        if (i == 0) {
            return ByteString.i;
        }
        SegmentedByteString.b(this.g, 0L, i);
        Segment segment = this.f;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            segment.getClass();
            int i5 = segment.c;
            int i6 = segment.b;
            if (i5 == i6) {
                j.i("s.limit == s.pos");
                return null;
            }
            i3 += i5 - i6;
            i4++;
            segment = segment.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        Segment segment2 = this.f;
        int i7 = 0;
        while (i2 < i) {
            segment2.getClass();
            bArr[i7] = segment2.a;
            i2 += segment2.c - segment2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = segment2.b;
            segment2.d = true;
            i7++;
            segment2 = segment2.f;
        }
        return new C0172SegmentedByteString(bArr, iArr);
    }

    public final Segment b0(int i) {
        if (i < 1 || i > 8192) {
            j.x("unexpected capacity");
            return null;
        }
        Segment segment = this.f;
        if (segment == null) {
            Segment segmentB = SegmentPool.b();
            this.f = segmentB;
            segmentB.g = segmentB;
            segmentB.f = segmentB;
            return segmentB;
        }
        Segment segment2 = segment.g;
        segment2.getClass();
        if (segment2.c + i <= 8192 && segment2.e) {
            return segment2;
        }
        Segment segmentB2 = SegmentPool.b();
        segment2.b(segmentB2);
        return segmentB2;
    }

    public final long c() {
        long j = this.g;
        if (j == 0) {
            return 0L;
        }
        Segment segment = this.f;
        segment.getClass();
        Segment segment2 = segment.g;
        segment2.getClass();
        int i = segment2.c;
        return (i >= 8192 || !segment2.e) ? j : j - ((long) (i - segment2.b));
    }

    public final Object clone() {
        Buffer buffer = new Buffer();
        if (this.g == 0) {
            return buffer;
        }
        Segment segment = this.f;
        segment.getClass();
        Segment segmentC = segment.c();
        buffer.f = segmentC;
        segmentC.g = segmentC;
        segmentC.f = segmentC;
        for (Segment segment2 = segment.f; segment2 != segment; segment2 = segment2.f) {
            Segment segment3 = segmentC.g;
            segment3.getClass();
            segment2.getClass();
            segment3.b(segment2.c());
        }
        buffer.g = this.g;
        return buffer;
    }

    public final void d(Buffer buffer, long j, long j2) {
        buffer.getClass();
        long j3 = j;
        SegmentedByteString.b(this.g, j3, j2);
        if (j2 == 0) {
            return;
        }
        buffer.g += j2;
        Segment segment = this.f;
        while (true) {
            segment.getClass();
            long j4 = segment.c - segment.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            segment = segment.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            segment.getClass();
            Segment segmentC = segment.c();
            int i = segmentC.b + ((int) j3);
            segmentC.b = i;
            segmentC.c = Math.min(i + ((int) j5), segmentC.c);
            Segment segment2 = buffer.f;
            if (segment2 == null) {
                segmentC.g = segmentC;
                segmentC.f = segmentC;
                buffer.f = segmentC;
            } else {
                Segment segment3 = segment2.g;
                segment3.getClass();
                segment3.b(segmentC);
            }
            j5 -= (long) (segmentC.c - segmentC.b);
            segment = segment.f;
            j3 = 0;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        long j = this.g;
        Buffer buffer = (Buffer) obj;
        if (j != buffer.g) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        Segment segment = this.f;
        segment.getClass();
        Segment segment2 = buffer.f;
        segment2.getClass();
        int i = segment.b;
        int i2 = segment2.b;
        long j2 = 0;
        while (j2 < this.g) {
            long jMin = Math.min(segment.c - i, segment2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (segment.a[i] != segment2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == segment.c) {
                segment = segment.f;
                segment.getClass();
                i = segment.b;
            }
            if (i2 == segment2.c) {
                segment2 = segment2.f;
                segment2.getClass();
                i2 = segment2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public final byte f(long j) {
        SegmentedByteString.b(this.g, j, 1L);
        Segment segment = this.f;
        segment.getClass();
        long j2 = this.g;
        if (j2 - j < j) {
            while (j2 > j) {
                segment = segment.g;
                segment.getClass();
                j2 -= (long) (segment.c - segment.b);
            }
            return segment.a[(int) ((((long) segment.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = segment.c;
            int i2 = segment.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return segment.a[(int) ((((long) i2) + j) - j3)];
            }
            segment = segment.f;
            segment.getClass();
            j3 = j4;
        }
    }

    public final void g0(ByteString byteString) {
        byteString.getClass();
        byteString.v(this, byteString.d());
    }

    @Override // okio.BufferedSource
    public final String h1() {
        return u0(Long.MAX_VALUE);
    }

    public final int hashCode() {
        Segment segment = this.f;
        if (segment == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = segment.c;
            for (int i3 = segment.b; i3 < i2; i3++) {
                i = (i * 31) + segment.a[i3];
            }
            segment = segment.f;
            segment.getClass();
        } while (segment != this.f);
        return i;
    }

    public final long i(long j, ByteString byteString) {
        byteString.getClass();
        long j2 = 0;
        if (j < 0) {
            j.v(e3.f(j, "fromIndex < 0: "));
            return 0L;
        }
        Segment segment = this.f;
        if (segment == null) {
            return -1L;
        }
        long j3 = this.g;
        if (j3 - j < j) {
            while (j3 > j) {
                segment = segment.g;
                segment.getClass();
                j3 -= (long) (segment.c - segment.b);
            }
            if (byteString.d() == 2) {
                byte bK = byteString.k(0);
                byte bK2 = byteString.k(1);
                while (j3 < this.g) {
                    byte[] bArr = segment.a;
                    int i = segment.c;
                    for (int i2 = (int) ((((long) segment.b) + j) - j3); i2 < i; i2++) {
                        byte b = bArr[i2];
                        if (b == bK || b == bK2) {
                            return ((long) (i2 - segment.b)) + j3;
                        }
                    }
                    j3 += (long) (segment.c - segment.b);
                    segment = segment.f;
                    segment.getClass();
                    j = j3;
                }
            } else {
                byte[] bArrJ = byteString.getF();
                while (j3 < this.g) {
                    byte[] bArr2 = segment.a;
                    int i3 = segment.c;
                    for (int i4 = (int) ((((long) segment.b) + j) - j3); i4 < i3; i4++) {
                        byte b2 = bArr2[i4];
                        for (byte b3 : bArrJ) {
                            if (b2 == b3) {
                                return ((long) (i4 - segment.b)) + j3;
                            }
                        }
                    }
                    j3 += (long) (segment.c - segment.b);
                    segment = segment.f;
                    segment.getClass();
                    j = j3;
                }
            }
            return -1L;
        }
        while (true) {
            long j4 = ((long) (segment.c - segment.b)) + j2;
            if (j4 > j) {
                break;
            }
            segment = segment.f;
            segment.getClass();
            j2 = j4;
        }
        if (byteString.d() == 2) {
            byte bK3 = byteString.k(0);
            byte bK4 = byteString.k(1);
            while (j2 < this.g) {
                byte[] bArr3 = segment.a;
                int i5 = segment.c;
                for (int i6 = (int) ((((long) segment.b) + j) - j2); i6 < i5; i6++) {
                    byte b4 = bArr3[i6];
                    if (b4 == bK3 || b4 == bK4) {
                        return ((long) (i6 - segment.b)) + j2;
                    }
                }
                j2 += (long) (segment.c - segment.b);
                segment = segment.f;
                segment.getClass();
                j = j2;
            }
        } else {
            byte[] bArrJ2 = byteString.getF();
            while (j2 < this.g) {
                byte[] bArr4 = segment.a;
                int i7 = segment.c;
                for (int i8 = (int) ((((long) segment.b) + j) - j2); i8 < i7; i8++) {
                    byte b5 = bArr4[i8];
                    for (byte b6 : bArrJ2) {
                        if (b5 == b6) {
                            return ((long) (i8 - segment.b)) + j2;
                        }
                    }
                }
                j2 += (long) (segment.c - segment.b);
                segment = segment.f;
                segment.getClass();
                j = j2;
            }
        }
        return -1L;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final long k(ByteString byteString) {
        byteString.getClass();
        return i(0L, byteString);
    }

    public final void l0(int i) {
        Segment segmentB0 = b0(1);
        byte[] bArr = segmentB0.a;
        int i2 = segmentB0.c;
        segmentB0.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.g++;
    }

    @Override // okio.BufferedSource
    public final void m0(Buffer buffer, long j) throws EOFException {
        long j2 = this.g;
        if (j2 >= j) {
            buffer.X0(this, j);
        } else {
            buffer.X0(this, j2);
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink m1(ByteString byteString) {
        g0(byteString);
        return this;
    }

    public final void n0(long j) {
        boolean z;
        if (j == 0) {
            l0(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                E0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = okio.internal.Buffer.a;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > okio.internal.Buffer.b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        Segment segmentB0 = b0(i);
        byte[] bArr2 = segmentB0.a;
        int i2 = segmentB0.c + i;
        while (j != 0) {
            i2--;
            bArr2[i2] = okio.internal.Buffer.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr2[i2 - 1] = 45;
        }
        segmentB0.c += i;
        this.g += (long) i;
    }

    @Override // okio.BufferedSource
    public final boolean o() {
        return this.g == 0;
    }

    @Override // okio.BufferedSource
    public final long o0(byte b, long j, long j2) {
        Segment segment;
        long j3 = j;
        long j4 = j2;
        long j5 = 0;
        if (0 > j3 || j3 > j4) {
            throw new IllegalArgumentException(("size=" + this.g + " fromIndex=" + j3 + " toIndex=" + j4).toString());
        }
        long j6 = this.g;
        if (j4 > j6) {
            j4 = j6;
        }
        long j7 = -1;
        if (j3 == j4 || (segment = this.f) == null) {
            return -1L;
        }
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                segment = segment.g;
                segment.getClass();
                j6 -= (long) (segment.c - segment.b);
            }
            while (j6 < j4) {
                byte[] bArr = segment.a;
                long j8 = j7;
                int iMin = (int) Math.min(segment.c, (((long) segment.b) + j4) - j6);
                for (int i = (int) ((((long) segment.b) + j3) - j6); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - segment.b)) + j6;
                    }
                }
                j6 += (long) (segment.c - segment.b);
                segment = segment.f;
                segment.getClass();
                j7 = j8;
                j3 = j6;
            }
            return j7;
        }
        while (true) {
            long j9 = ((long) (segment.c - segment.b)) + j5;
            if (j9 > j3) {
                break;
            }
            segment = segment.f;
            segment.getClass();
            j5 = j9;
        }
        while (j5 < j4) {
            byte[] bArr2 = segment.a;
            int iMin2 = (int) Math.min(segment.c, (((long) segment.b) + j4) - j5);
            for (int i2 = (int) ((((long) segment.b) + j3) - j5); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - segment.b)) + j5;
                }
            }
            j5 += (long) (segment.c - segment.b);
            segment = segment.f;
            segment.getClass();
            j3 = j5;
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
        long j2 = this.g;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        buffer.X0(this, j);
        return j;
    }

    @Override // okio.Source
    public final Timeout q() {
        return Timeout.d;
    }

    public final void r0(long j) {
        if (j == 0) {
            l0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        Segment segmentB0 = b0(i);
        byte[] bArr = segmentB0.a;
        int i2 = segmentB0.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = okio.internal.Buffer.a[(int) (15 & j)];
            j >>>= 4;
        }
        segmentB0.c += i;
        this.g += (long) i;
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        SegmentedByteString.b(bArr.length, i, i2);
        Segment segment = this.f;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i2, segment.c - segment.b);
        byte[] bArr2 = segment.a;
        int i3 = segment.b;
        ArraysKt.k(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = segment.b + iMin;
        segment.b = i4;
        this.g -= (long) iMin;
        if (i4 == segment.c) {
            this.f = segment.a();
            SegmentPool.a(segment);
        }
        return iMin;
    }

    @Override // okio.BufferedSource
    public final byte readByte() throws EOFException {
        if (this.g == 0) {
            throw new EOFException();
        }
        Segment segment = this.f;
        segment.getClass();
        int i = segment.b;
        int i2 = segment.c;
        int i3 = i + 1;
        byte b = segment.a[i];
        this.g--;
        if (i3 != i2) {
            segment.b = i3;
            return b;
        }
        this.f = segment.a();
        SegmentPool.a(segment);
        return b;
    }

    @Override // okio.BufferedSource
    public final void readFully(byte[] bArr) throws EOFException {
        bArr.getClass();
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // okio.BufferedSource
    public final int readInt() throws EOFException {
        if (this.g < 4) {
            throw new EOFException();
        }
        Segment segment = this.f;
        segment.getClass();
        int i = segment.b;
        int i2 = segment.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = segment.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.g -= 4;
        if (i5 != i2) {
            segment.b = i5;
            return i6;
        }
        this.f = segment.a();
        SegmentPool.a(segment);
        return i6;
    }

    @Override // okio.BufferedSource
    public final long readLong() throws EOFException {
        if (this.g < 8) {
            throw new EOFException();
        }
        Segment segment = this.f;
        segment.getClass();
        int i = segment.b;
        int i2 = segment.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = segment.a;
        int i3 = i + 7;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j2 = j | (((long) bArr[i3]) & 255);
        this.g -= 8;
        if (i4 != i2) {
            segment.b = i4;
            return j2;
        }
        this.f = segment.a();
        SegmentPool.a(segment);
        return j2;
    }

    @Override // okio.BufferedSource
    public final short readShort() throws EOFException {
        if (this.g < 2) {
            throw new EOFException();
        }
        Segment segment = this.f;
        segment.getClass();
        int i = segment.b;
        int i2 = segment.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = segment.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.g -= 2;
        if (i5 == i2) {
            this.f = segment.a();
            SegmentPool.a(segment);
        } else {
            segment.b = i5;
        }
        return (short) i6;
    }

    public final boolean s(int i, long j, ByteString byteString) {
        byteString.getClass();
        if (i >= 0 && j >= 0 && ((long) i) + j <= this.g && i <= byteString.d()) {
            return i == 0 || okio.internal.Buffer.a(this, byteString, j, j + 1, i) != -1;
        }
        return false;
    }

    @Override // okio.BufferedSource
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            Segment segment = this.f;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, segment.c - segment.b);
            long j2 = iMin;
            this.g -= j2;
            j -= j2;
            int i = segment.b + iMin;
            segment.b = i;
            if (i == segment.c) {
                this.f = segment.a();
                SegmentPool.a(segment);
            }
        }
    }

    @Override // okio.BufferedSource
    public final boolean t(long j) {
        return this.g >= j;
    }

    public final String toString() {
        return T().toString();
    }

    @Override // okio.BufferedSource
    public final String u0(long j) throws EOFException {
        if (j < 0) {
            j.v(e3.f(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jO0 = o0((byte) 10, 0L, j2);
        if (jO0 != -1) {
            return okio.internal.Buffer.c(this, jO0);
        }
        if (j2 < this.g && f(j2 - 1) == 13 && f(j2) == 10) {
            return okio.internal.Buffer.c(this, j2);
        }
        Buffer buffer = new Buffer();
        d(buffer, 0L, Math.min(32L, this.g));
        throw new EOFException("\\n not found: limit=" + Math.min(this.g, j) + " content=" + buffer.I(buffer.g).e() + (char) 8230);
    }

    @Override // okio.BufferedSource
    public final long u1(Sink sink) {
        long j = this.g;
        if (j > 0) {
            sink.X0(this, j);
        }
        return j;
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        SegmentedByteString.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            Segment segmentB0 = b0(1);
            int iMin = Math.min(i3 - i, 8192 - segmentB0.c);
            int i4 = i + iMin;
            ArraysKt.k(segmentB0.c, i, i4, bArr, segmentB0.a);
            segmentB0.c += iMin;
            i = i4;
        }
        this.g += j;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeByte(int i) {
        l0(i);
        return this;
    }

    /* JADX INFO: renamed from: writeInt, reason: collision with other method in class */
    public final void m3writeInt(int i) {
        Segment segmentB0 = b0(4);
        byte[] bArr = segmentB0.a;
        int i2 = segmentB0.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        segmentB0.c = i2 + 4;
        this.g += 4;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeShort(int i) {
        x0(i);
        return this;
    }

    public final void x0(int i) {
        Segment segmentB0 = b0(2);
        byte[] bArr = segmentB0.a;
        int i2 = segmentB0.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        segmentB0.c = i2 + 2;
        this.g += 2;
    }

    @Override // okio.BufferedSource
    public final void z(long j) throws EOFException {
        if (this.g < j) {
            throw new EOFException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, okio.Sink
    public final void close() {
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public final void flush() {
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    /* JADX INFO: renamed from: h */
    public final Buffer getG() {
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            Segment segmentB0 = b0(1);
            int iMin = Math.min(i, 8192 - segmentB0.c);
            byteBuffer.get(segmentB0.a, segmentB0.c, iMin);
            i -= iMin;
            segmentB0.c += iMin;
        }
        this.g += (long) iRemaining;
        return iRemaining;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeInt(int i) {
        m3writeInt(i);
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink write(byte[] bArr) {
        bArr.getClass();
        write(bArr, 0, bArr.length);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        Segment segment = this.f;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), segment.c - segment.b);
        byteBuffer.put(segment.a, segment.b, iMin);
        int i = segment.b + iMin;
        segment.b = i;
        this.g -= (long) iMin;
        if (i == segment.c) {
            this.f = segment.a();
            SegmentPool.a(segment);
        }
        return iMin;
    }
}
