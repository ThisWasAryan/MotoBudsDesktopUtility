package okhttp3.internal.http2;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.l;
import defpackage.u0;
import defpackage.wa;
import defpackage.y5;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.concurrent.TaskQueue;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.RealBufferedSource;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/http2/Http2Reader;", "Ljava/io/Closeable;", "ContinuationSource", "Handler", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class Http2Reader implements Closeable {
    public static final Logger i;
    public final BufferedSource f;
    public final ContinuationSource g;
    public final Hpack.Reader h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http2/Http2Reader$Companion;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static int a(int i, int i2, int i3) throws IOException {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            y5.j(e3.e(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
            return 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lokhttp3/internal/http2/Http2Reader$Handler;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public interface Handler {
    }

    static {
        Logger logger = Logger.getLogger(Http2.class.getName());
        logger.getClass();
        i = logger;
    }

    public Http2Reader(BufferedSource bufferedSource) {
        bufferedSource.getClass();
        this.f = bufferedSource;
        ContinuationSource continuationSource = new ContinuationSource(bufferedSource);
        this.g = continuationSource;
        this.h = new Hpack.Reader(continuationSource);
    }

    /* JADX WARN: Code duplicated, block: B:172:0x026a  */
    /* JADX WARN: Code duplicated, block: B:174:0x026e  */
    /* JADX WARN: Code duplicated, block: B:224:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:75:0x0115  */
    /* JADX WARN: Code duplicated, block: B:95:0x0143  */
    public final boolean a(boolean z, Http2Connection.ReaderRunnable readerRunnable) throws Exception {
        int i2;
        ByteString byteStringI;
        Http2Connection http2Connection;
        Logger logger = i;
        BufferedSource bufferedSource = this.f;
        try {
            bufferedSource.z(9L);
            int iM = _UtilCommonKt.m(bufferedSource);
            if (iM > 16384) {
                y5.j(wa.e(iM, "FRAME_SIZE_ERROR: "));
                return false;
            }
            int i3 = bufferedSource.readByte() & 255;
            byte b = bufferedSource.readByte();
            int i4 = b & 255;
            int i5 = bufferedSource.readInt() & Integer.MAX_VALUE;
            if (i3 != 8 && logger.isLoggable(Level.FINE)) {
                logger.fine(Http2.b(true, i5, iM, i3, i4));
            }
            if (z && i3 != 4) {
                y5.t(Http2.a(i3), "Expected a SETTINGS frame but was ");
                return false;
            }
            ErrorCode errorCode = null;
            switch (i3) {
                case 0:
                    if (i5 == 0) {
                        y5.j("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                        return false;
                    }
                    boolean z2 = (b & 1) != 0;
                    if ((b & 32) != 0) {
                        y5.j("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                        return false;
                    }
                    int i6 = (b & 8) != 0 ? bufferedSource.readByte() & 255 : 0;
                    readerRunnable.b(z2, i5, bufferedSource, Companion.a(iM, i4, i6));
                    bufferedSource.skip(i6);
                    return true;
                case 1:
                    if (i5 == 0) {
                        y5.j("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                        return false;
                    }
                    boolean z3 = (b & 1) != 0;
                    int i7 = (b & 8) != 0 ? bufferedSource.readByte() & 255 : 0;
                    if ((b & 32) != 0) {
                        d(readerRunnable, i5);
                        iM -= 5;
                    }
                    readerRunnable.c(i5, c(Companion.a(iM, i4, i7), i7, i4, i5), z3);
                    return true;
                case 2:
                    if (iM != 5) {
                        y5.j(e3.j("TYPE_PRIORITY length: ", iM, " != 5"));
                        return false;
                    }
                    if (i5 != 0) {
                        d(readerRunnable, i5);
                        return true;
                    }
                    y5.j("TYPE_PRIORITY streamId == 0");
                    return false;
                case 3:
                    if (iM != 4) {
                        y5.j(e3.j("TYPE_RST_STREAM length: ", iM, " != 4"));
                        return false;
                    }
                    if (i5 == 0) {
                        y5.j("TYPE_RST_STREAM streamId == 0");
                        return false;
                    }
                    int i8 = bufferedSource.readInt();
                    ErrorCode.g.getClass();
                    for (ErrorCode errorCode2 : ErrorCode.values()) {
                        if (errorCode2.f == i8) {
                            errorCode = errorCode2;
                            if (errorCode != null) {
                                readerRunnable.j(i5, errorCode);
                                return true;
                            }
                            y5.j(wa.e(i8, "TYPE_RST_STREAM unexpected error code: "));
                            return false;
                        }
                    }
                    if (errorCode != null) {
                        readerRunnable.j(i5, errorCode);
                        return true;
                    }
                    y5.j(wa.e(i8, "TYPE_RST_STREAM unexpected error code: "));
                    return false;
                case 4:
                    if (i5 != 0) {
                        y5.j("TYPE_SETTINGS streamId != 0");
                        return false;
                    }
                    if ((b & 1) != 0) {
                        if (iM != 0) {
                            y5.j("FRAME_SIZE_ERROR ack frame should be empty!");
                            return false;
                        }
                        return true;
                    }
                    if (iM % 6 != 0) {
                        y5.j(wa.e(iM, "TYPE_SETTINGS length % 6 != 0: "));
                        return false;
                    }
                    Settings settings = new Settings();
                    IntProgression intProgressionH = RangesKt.h(6, RangesKt.i(0, iM));
                    int i9 = intProgressionH.f;
                    int i10 = intProgressionH.g;
                    int i11 = intProgressionH.h;
                    if ((i11 > 0 && i9 <= i10) || (i11 < 0 && i10 <= i9)) {
                        while (true) {
                            short s = bufferedSource.readShort();
                            byte[] bArr = _UtilCommonKt.a;
                            int i12 = s & 65535;
                            i2 = bufferedSource.readInt();
                            if (i12 != 2) {
                                if (i12 != 4) {
                                    if (i12 == 5 && (i2 < 16384 || i2 > 16777215)) {
                                    }
                                } else if (i2 < 0) {
                                    y5.j("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    return false;
                                }
                            } else if (i2 != 0 && i2 != 1) {
                                y5.j("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                return false;
                            }
                            settings.b(i12, i2);
                            if (i9 != i10) {
                                i9 += i11;
                            }
                        }
                        y5.j(wa.e(i2, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                        return false;
                    }
                    Http2Connection http2Connection2 = Http2Connection.this;
                    TaskQueue.c(http2Connection2.m, l.p(new StringBuilder(), http2Connection2.h, " applyAndAckSettings"), 0L, new u0(readerRunnable, 9, settings), 6);
                    return true;
                case 5:
                    if (i5 == 0) {
                        y5.j("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                        return false;
                    }
                    int i13 = (b & 8) != 0 ? bufferedSource.readByte() & 255 : 0;
                    readerRunnable.h(bufferedSource.readInt() & Integer.MAX_VALUE, c(Companion.a(iM - 4, i4, i13), i13, i4, i5));
                    return true;
                case 6:
                    if (iM != 8) {
                        y5.j(wa.e(iM, "TYPE_PING length != 8: "));
                        return false;
                    }
                    if (i5 == 0) {
                        readerRunnable.f(bufferedSource.readInt(), bufferedSource.readInt(), (b & 1) != 0);
                        return true;
                    }
                    y5.j("TYPE_PING streamId != 0");
                    return false;
                case 7:
                    if (iM < 8) {
                        y5.j(wa.e(iM, "TYPE_GOAWAY length < 8: "));
                        return false;
                    }
                    if (i5 != 0) {
                        y5.j("TYPE_GOAWAY streamId != 0");
                        return false;
                    }
                    int i14 = bufferedSource.readInt();
                    int i15 = bufferedSource.readInt();
                    int i16 = iM - 8;
                    ErrorCode.g.getClass();
                    for (ErrorCode errorCode3 : ErrorCode.values()) {
                        if (errorCode3.f == i15) {
                            errorCode = errorCode3;
                            if (errorCode != null) {
                                y5.j(wa.e(i15, "TYPE_GOAWAY unexpected error code: "));
                                return false;
                            }
                            byteStringI = ByteString.i;
                            if (i16 > 0) {
                                byteStringI = bufferedSource.I(i16);
                            }
                            byteStringI.getClass();
                            byteStringI.d();
                            http2Connection = Http2Connection.this;
                            synchronized (http2Connection) {
                                Object[] array = http2Connection.g.values().toArray(new Http2Stream[0]);
                                http2Connection.k = true;
                            }
                            for (Http2Stream http2Stream : (Http2Stream[]) array) {
                                if (http2Stream.f <= i14 && http2Stream.i()) {
                                    ErrorCode errorCode4 = ErrorCode.REFUSED_STREAM;
                                    synchronized (http2Stream) {
                                        if (http2Stream.h() == null) {
                                            http2Stream.q = errorCode4;
                                            http2Stream.notifyAll();
                                        }
                                        break;
                                    }
                                    Http2Connection.this.d(http2Stream.f);
                                }
                            }
                            return true;
                        }
                    }
                    if (errorCode != null) {
                        y5.j(wa.e(i15, "TYPE_GOAWAY unexpected error code: "));
                        return false;
                    }
                    byteStringI = ByteString.i;
                    if (i16 > 0) {
                        byteStringI = bufferedSource.I(i16);
                    }
                    byteStringI.getClass();
                    byteStringI.d();
                    http2Connection = Http2Connection.this;
                    synchronized (http2Connection) {
                        Object[] array2 = http2Connection.g.values().toArray(new Http2Stream[0]);
                        http2Connection.k = true;
                        while (i < r2) {
                            if (http2Stream.f <= i14) {
                            }
                        }
                        return true;
                    }
                case 8:
                    try {
                        if (iM != 4) {
                            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + iM);
                        }
                        long j = 2147483647L & ((long) bufferedSource.readInt());
                        if (j == 0) {
                            throw new IOException("windowSizeIncrement was 0");
                        }
                        if (logger.isLoggable(Level.FINE)) {
                            logger.fine(Http2.c(true, i5, iM, j));
                        }
                        Http2Connection http2Connection3 = Http2Connection.this;
                        if (i5 == 0) {
                            synchronized (http2Connection3) {
                                http2Connection3.z += j;
                                http2Connection3.notifyAll();
                            }
                            return true;
                        }
                        Http2Stream http2StreamC = http2Connection3.c(i5);
                        if (http2StreamC != null) {
                            synchronized (http2StreamC) {
                                http2StreamC.j += j;
                                if (j > 0) {
                                    http2StreamC.notifyAll();
                                }
                                break;
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        logger.fine(Http2.b(true, i5, iM, 8, i4));
                        throw e;
                    }
                default:
                    bufferedSource.skip(iM);
                    return true;
            }
        } catch (EOFException unused) {
        }
    }

    public final List c(int i2, int i3, int i4, int i5) throws IOException {
        ContinuationSource continuationSource = this.g;
        continuationSource.j = i2;
        continuationSource.g = i2;
        continuationSource.k = i3;
        continuationSource.h = i4;
        continuationSource.i = i5;
        Hpack.Reader reader = this.h;
        RealBufferedSource realBufferedSource = reader.c;
        ArrayList arrayList = reader.b;
        while (!realBufferedSource.o()) {
            byte b = realBufferedSource.readByte();
            byte[] bArr = _UtilCommonKt.a;
            int i6 = b & 255;
            if (i6 == 128) {
                y5.j("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iE = reader.e(i6, 127);
                int i7 = iE - 1;
                if (i7 >= 0) {
                    Header[] headerArr = Hpack.a;
                    if (i7 <= headerArr.length - 1) {
                        arrayList.add(headerArr[i7]);
                    }
                }
                int length = reader.e + 1 + (i7 - Hpack.a.length);
                if (length >= 0) {
                    Header[] headerArr2 = reader.d;
                    if (length < headerArr2.length) {
                        Header header = headerArr2[length];
                        header.getClass();
                        arrayList.add(header);
                    }
                }
                y5.j(wa.e(iE, "Header index too large "));
                return null;
            }
            if (i6 == 64) {
                Header[] headerArr3 = Hpack.a;
                ByteString byteStringD = reader.d();
                Hpack.a(byteStringD);
                reader.c(new Header(byteStringD, reader.d()));
            } else if ((b & 64) == 64) {
                reader.c(new Header(reader.b(reader.e(i6, 63) - 1), reader.d()));
            } else if ((b & 32) == 32) {
                int iE2 = reader.e(i6, 31);
                reader.a = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + reader.a);
                }
                int i8 = reader.g;
                if (iE2 < i8) {
                    if (iE2 == 0) {
                        Header[] headerArr4 = reader.d;
                        ArraysKt.t(0, headerArr4.length, null, headerArr4);
                        reader.e = reader.d.length - 1;
                        reader.f = 0;
                        reader.g = 0;
                    } else {
                        reader.a(i8 - iE2);
                    }
                }
            } else if (i6 == 16 || i6 == 0) {
                Header[] headerArr5 = Hpack.a;
                ByteString byteStringD2 = reader.d();
                Hpack.a(byteStringD2);
                arrayList.add(new Header(byteStringD2, reader.d()));
            } else {
                arrayList.add(new Header(reader.b(reader.e(i6, 15) - 1), reader.d()));
            }
        }
        List listK0 = CollectionsKt.k0(arrayList);
        arrayList.clear();
        return listK0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
    }

    public final void d(Http2Connection.ReaderRunnable readerRunnable, int i2) {
        BufferedSource bufferedSource = this.f;
        bufferedSource.readInt();
        bufferedSource.readByte();
        byte[] bArr = _UtilCommonKt.a;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http2/Http2Reader$ContinuationSource;", "Lokio/Source;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class ContinuationSource implements Source {
        public final BufferedSource f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;

        public ContinuationSource(BufferedSource bufferedSource) {
            bufferedSource.getClass();
            this.f = bufferedSource;
        }

        @Override // okio.Source
        public final long p1(Buffer buffer, long j) throws IOException {
            int i;
            int i2;
            buffer.getClass();
            do {
                int i3 = this.j;
                BufferedSource bufferedSource = this.f;
                if (i3 == 0) {
                    bufferedSource.skip(this.k);
                    this.k = 0;
                    if ((this.h & 4) == 0) {
                        i = this.i;
                        int iM = _UtilCommonKt.m(bufferedSource);
                        this.j = iM;
                        this.g = iM;
                        int i4 = bufferedSource.readByte() & 255;
                        this.h = bufferedSource.readByte() & 255;
                        Logger logger = Http2Reader.i;
                        if (logger.isLoggable(Level.FINE)) {
                            ByteString byteString = Http2.a;
                            logger.fine(Http2.b(true, this.i, this.g, i4, this.h));
                        }
                        i2 = bufferedSource.readInt() & Integer.MAX_VALUE;
                        this.i = i2;
                        if (i4 != 9) {
                            throw new IOException(i4 + " != TYPE_CONTINUATION");
                        }
                    }
                } else {
                    long jP1 = bufferedSource.p1(buffer, Math.min(j, i3));
                    if (jP1 != -1) {
                        this.j -= (int) jP1;
                        return jP1;
                    }
                }
                return -1L;
            } while (i2 == i);
            y5.j("TYPE_CONTINUATION streamId changed");
            return 0L;
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: q */
        public final Timeout getG() {
            return this.f.getG();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }
}
