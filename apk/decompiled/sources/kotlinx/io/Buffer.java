package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import defpackage.y5;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/io/Buffer;", "Lkotlinx/io/Source;", "Lkotlinx/io/Sink;", "kotlinx-io-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Buffer implements Source, Sink {
    public Segment f;
    public Segment g;
    public long h;

    @Override // kotlinx.io.Sink
    public final long J0(RawSource rawSource) {
        rawSource.getClass();
        long j = 0;
        while (true) {
            long jW0 = rawSource.w0(this, 8192L);
            if (jW0 == -1) {
                return j;
            }
            j += jW0;
        }
    }

    @Override // kotlinx.io.Sink
    public final void P(short s) {
        Segment segmentI = i(2);
        byte[] bArr = segmentI.a;
        int i = segmentI.c;
        bArr[i] = (byte) ((s >>> 8) & 255);
        bArr[i + 1] = (byte) (s & 255);
        segmentI.c = i + 2;
        this.h += 2;
    }

    @Override // kotlinx.io.RawSink
    public final void Y(Buffer buffer, long j) {
        Segment segmentB;
        if (buffer == this) {
            j.x("source == this");
            return;
        }
        _UtilKt.b(buffer.h, j);
        while (j > 0) {
            Segment segment = buffer.f;
            segment.getClass();
            int i = 0;
            if (j < segment.b()) {
                Segment segment2 = this.g;
                if (segment2 != null && segment2.e) {
                    long j2 = ((long) segment2.c) + j;
                    SegmentCopyTracker segmentCopyTracker = segment2.d;
                    if (j2 - ((long) (segmentCopyTracker != null ? segmentCopyTracker.b() : false ? 0 : segment2.b)) <= 8192) {
                        Segment segment3 = buffer.f;
                        segment3.getClass();
                        segment3.g(segment2, (int) j);
                        buffer.h -= j;
                        this.h += j;
                        return;
                    }
                }
                Segment segment4 = buffer.f;
                segment4.getClass();
                int i2 = (int) j;
                if (i2 <= 0 || i2 > segment4.c - segment4.b) {
                    j.x("byteCount out of range");
                    return;
                }
                if (i2 >= 1024) {
                    segmentB = segment4.f();
                } else {
                    segmentB = SegmentPool.b();
                    byte[] bArr = segment4.a;
                    byte[] bArr2 = segmentB.a;
                    int i3 = segment4.b;
                    ArraysKt.q(bArr, bArr2, 0, i3, i3 + i2, 2);
                }
                segmentB.c = segmentB.b + i2;
                segment4.b += i2;
                Segment segment5 = segment4.g;
                if (segment5 != null) {
                    segment5.e(segmentB);
                } else {
                    segmentB.f = segment4;
                    segment4.g = segmentB;
                }
                buffer.f = segmentB;
            }
            Segment segment6 = buffer.f;
            segment6.getClass();
            long jB = segment6.b();
            Segment segmentD = segment6.d();
            buffer.f = segmentD;
            if (segmentD == null) {
                buffer.g = null;
            }
            if (this.f == null) {
                this.f = segment6;
                this.g = segment6;
            } else {
                Segment segment7 = this.g;
                segment7.getClass();
                segment7.e(segment6);
                Segment segment8 = segment6.g;
                if (segment8 == null) {
                    j.m("cannot compact");
                    return;
                }
                if (segment8.e) {
                    int i4 = segment6.c - segment6.b;
                    int i5 = 8192 - segment8.c;
                    segment8.getClass();
                    SegmentCopyTracker segmentCopyTracker2 = segment8.d;
                    if (!(segmentCopyTracker2 != null ? segmentCopyTracker2.b() : false)) {
                        Segment segment9 = segment6.g;
                        segment9.getClass();
                        i = segment9.b;
                    }
                    if (i4 <= i5 + i) {
                        Segment segment10 = segment6.g;
                        segment10.getClass();
                        segment6.g(segment10, i4);
                        if (segment6.d() != null) {
                            j.m("Check failed.");
                            return;
                        } else {
                            SegmentPool.a(segment6);
                            segment6 = segment10;
                        }
                    }
                }
                this.g = segment6;
                if (segment6.g == null) {
                    this.f = segment6;
                }
            }
            buffer.h -= jB;
            this.h += jB;
            j -= jB;
        }
    }

    public final byte a(long j) {
        long j2 = 0;
        if (j < 0 || j >= this.h) {
            y5.q(l.i(this.h, "))", wa.i(j, "position (", ") is not within the range [0..size(")));
            return (byte) 0;
        }
        Segment segment = this.f;
        if (j == 0) {
            segment.getClass();
            return segment.c(0);
        }
        segment.getClass();
        long j3 = this.h;
        if (j3 - j < j) {
            Segment segment2 = this.g;
            while (segment2 != null && j3 > j) {
                j3 -= (long) (segment2.c - segment2.b);
                if (j3 <= j) {
                    break;
                }
                segment2 = segment2.g;
            }
            segment2.getClass();
            return segment2.c((int) (j - j3));
        }
        Segment segment3 = this.f;
        while (segment3 != null) {
            long j4 = ((long) (segment3.c - segment3.b)) + j2;
            if (j4 > j) {
                break;
            }
            segment3 = segment3.f;
            j2 = j4;
        }
        segment3.getClass();
        return segment3.c((int) (j - j2));
    }

    public final void c(RawSink rawSink, long j) throws EOFException {
        rawSink.getClass();
        if (j < 0) {
            j.v(wa.f(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = this.h;
        if (j2 >= j) {
            rawSink.Y(this, j);
        } else {
            rawSink.Y(this, j2);
            throw new EOFException(l.i(this.h, " bytes were written.", wa.i(j, "Buffer exhausted before writing ", " bytes. Only ")));
        }
    }

    public final void d() {
        Segment segment = this.f;
        segment.getClass();
        Segment segment2 = segment.f;
        this.f = segment2;
        if (segment2 == null) {
            this.g = null;
        } else {
            segment2.g = null;
        }
        segment.f = null;
        SegmentPool.a(segment);
    }

    public final /* synthetic */ void e() {
        Segment segment = this.g;
        segment.getClass();
        Segment segment2 = segment.g;
        this.g = segment2;
        if (segment2 == null) {
            this.f = null;
        } else {
            segment2.f = null;
        }
        segment.g = null;
        SegmentPool.a(segment);
    }

    @Override // kotlinx.io.Source
    public final int e0(byte[] bArr, int i, int i2) {
        bArr.getClass();
        _UtilKt.a(bArr.length, i, i2);
        Segment segment = this.f;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i2 - i, segment.b());
        int i3 = (i + iMin) - i;
        byte[] bArr2 = segment.a;
        int i4 = segment.b;
        ArraysKt.k(i, i4, i4 + i3, bArr2, bArr);
        segment.b += i3;
        this.h -= (long) iMin;
        if (SegmentKt.b(segment)) {
            d();
        }
        return iMin;
    }

    public final void f(long j) throws EOFException {
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.h + ", required: " + j + ')');
    }

    public final long g(RawSink rawSink) {
        rawSink.getClass();
        long j = this.h;
        if (j > 0) {
            rawSink.Y(this, j);
        }
        return j;
    }

    public final /* synthetic */ Segment i(int i) {
        if (i < 1 || i > 8192) {
            j.v(e3.j("unexpected capacity (", i, "), should be in range [1, 8192]"));
            return null;
        }
        Segment segment = this.g;
        if (segment == null) {
            Segment segmentB = SegmentPool.b();
            this.f = segmentB;
            this.g = segmentB;
            return segmentB;
        }
        if (segment.c + i <= 8192 && segment.e) {
            return segment;
        }
        Segment segmentB2 = SegmentPool.b();
        segment.e(segmentB2);
        this.g = segmentB2;
        return segmentB2;
    }

    @Override // kotlinx.io.Sink
    public final void i0(byte b) {
        Segment segmentI = i(1);
        byte[] bArr = segmentI.a;
        int i = segmentI.c;
        segmentI.c = i + 1;
        bArr[i] = b;
        this.h++;
    }

    @Override // kotlinx.io.Sink
    public final void j0(Source source, long j) throws EOFException {
        if (j < 0) {
            j.v(wa.f(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            long jW0 = source.w0(this, j2);
            if (jW0 == -1) {
                throw new EOFException(l.i(j - j2, " were read.", wa.i(j, "Source exhausted before reading ", " bytes. Only ")));
            }
            j2 -= jW0;
        }
    }

    @Override // kotlinx.io.Source
    public final boolean o() {
        return this.h == 0;
    }

    @Override // kotlinx.io.Source
    public final RealSource peek() {
        return new RealSource(new PeekSource(this));
    }

    @Override // kotlinx.io.Source
    public final byte readByte() throws EOFException {
        Segment segment = this.f;
        if (segment == null) {
            f(1L);
            throw null;
        }
        int iB = segment.b();
        if (iB == 0) {
            d();
            return readByte();
        }
        byte[] bArr = segment.a;
        int i = segment.b;
        segment.b = i + 1;
        byte b = bArr[i];
        this.h--;
        if (iB == 1) {
            d();
        }
        return b;
    }

    public final int readInt() throws EOFException {
        Segment segment = this.f;
        if (segment == null) {
            f(4L);
            throw null;
        }
        int iB = segment.b();
        if (iB < 4) {
            z(4L);
            if (iB == 0) {
                d();
                return readInt();
            }
            return (readShort() & 65535) | (readShort() << 16);
        }
        byte[] bArr = segment.a;
        int i = segment.b;
        int i2 = (bArr[i + 3] & 255) | ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        segment.b = i + 4;
        this.h -= 4;
        if (iB == 4) {
            d();
        }
        return i2;
    }

    public final long readLong() throws EOFException {
        Segment segment = this.f;
        if (segment == null) {
            f(8L);
            throw null;
        }
        int iB = segment.b();
        if (iB < 8) {
            z(8L);
            if (iB != 0) {
                return (((long) readInt()) << 32) | (((long) readInt()) & 4294967295L);
            }
            d();
            return readLong();
        }
        byte[] bArr = segment.a;
        int i = segment.b;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8) | (((long) bArr[i + 7]) & 255);
        segment.b = i + 8;
        this.h -= 8;
        if (iB == 8) {
            d();
        }
        return j;
    }

    public final short readShort() throws EOFException {
        Segment segment = this.f;
        if (segment == null) {
            f(2L);
            throw null;
        }
        int iB = segment.b();
        if (iB < 2) {
            z(2L);
            if (iB == 0) {
                d();
                return readShort();
            }
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = segment.a;
        int i = segment.b;
        short s = (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
        segment.b = i + 2;
        this.h -= 2;
        if (iB == 2) {
            d();
        }
        return s;
    }

    public final void skip(long j) throws EOFException {
        if (j < 0) {
            j.v(wa.f(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            Segment segment = this.f;
            if (segment == null) {
                throw new EOFException(wa.f(j, "Buffer exhausted before skipping ", " bytes."));
            }
            int iMin = (int) Math.min(j2, segment.c - segment.b);
            long j3 = iMin;
            this.h -= j3;
            j2 -= j3;
            int i = segment.b + iMin;
            segment.b = i;
            if (i == segment.c) {
                d();
            }
        }
    }

    @Override // kotlinx.io.Source
    public final boolean t(long j) {
        if (j >= 0) {
            return this.h >= j;
        }
        j.v(wa.f(j, "byteCount: ", " < 0"));
        return false;
    }

    public final String toString() {
        long j = this.h;
        if (j == 0) {
            return "Buffer(size=0)";
        }
        int iMin = (int) Math.min(64L, j);
        StringBuilder sb = new StringBuilder((iMin * 2) + (this.h > 64 ? 1 : 0));
        int i = 0;
        for (Segment segment = this.f; segment != null; segment = segment.f) {
            int i2 = 0;
            while (i < iMin && i2 < segment.b()) {
                int i3 = i2 + 1;
                byte bC = segment.c(i2);
                i++;
                char[] cArr = _UtilKt.a;
                sb.append(cArr[(bC >> 4) & 15]);
                sb.append(cArr[bC & 15]);
                i2 = i3;
            }
        }
        if (this.h > 64) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.h + " hex=" + ((Object) sb) + ')';
    }

    @Override // kotlinx.io.RawSource
    public final long w0(Buffer buffer, long j) {
        buffer.getClass();
        if (j < 0) {
            j.v(wa.f(j, "byteCount (", ") < 0"));
            return 0L;
        }
        long j2 = this.h;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        buffer.Y(this, j);
        return j;
    }

    @Override // kotlinx.io.Sink
    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        _UtilKt.a(bArr.length, i, i2);
        int i3 = i;
        while (i3 < i2) {
            Segment segmentI = i(1);
            int iMin = Math.min(i2 - i3, segmentI.a()) + i3;
            ArraysKt.k(segmentI.c, i3, iMin, bArr, segmentI.a);
            segmentI.c = (iMin - i3) + segmentI.c;
            i3 = iMin;
        }
        this.h += (long) (i2 - i);
    }

    @Override // kotlinx.io.Sink
    public final void writeInt(int i) {
        Segment segmentI = i(4);
        byte[] bArr = segmentI.a;
        int i2 = segmentI.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        segmentI.c = i2 + 4;
        this.h += 4;
    }

    @Override // kotlinx.io.Sink
    public final void writeLong(long j) {
        Segment segmentI = i(8);
        byte[] bArr = segmentI.a;
        int i = segmentI.c;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        segmentI.c = i + 8;
        this.h += 8;
    }

    @Override // kotlinx.io.Source
    public final void z(long j) throws EOFException {
        if (j < 0) {
            j.v(e3.f(j, "byteCount: "));
            return;
        }
        if (this.h >= j) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.h + ", required: " + j + ')');
    }

    @Override // java.lang.AutoCloseable, kotlinx.io.RawSink
    public final void close() {
    }

    @Override // kotlinx.io.Sink
    public final void e1() {
    }

    @Override // kotlinx.io.RawSink, java.io.Flushable
    public final void flush() {
    }

    @Override // kotlinx.io.Source, kotlinx.io.Sink
    /* JADX INFO: renamed from: h */
    public final Buffer getH() {
        return this;
    }
}
