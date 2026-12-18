package okhttp3.internal.http2;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.concurrent.Lockable;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lokhttp3/internal/http2/Http2Writer;", "Ljava/io/Closeable;", "Lokhttp3/internal/concurrent/Lockable;", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Http2Writer implements Closeable, Lockable {
    public static final Logger k = Logger.getLogger(Http2.class.getName());
    public final BufferedSink f;
    public final Buffer g;
    public int h;
    public boolean i;
    public final Hpack.Writer j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lokhttp3/internal/http2/Http2Writer$Companion;", "", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "logger", "Ljava/util/logging/Logger;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public Http2Writer(BufferedSink bufferedSink) {
        bufferedSink.getClass();
        this.f = bufferedSink;
        Buffer buffer = new Buffer();
        this.g = buffer;
        this.h = 16384;
        this.j = new Hpack.Writer(buffer);
    }

    public final void a(Settings settings) {
        settings.getClass();
        synchronized (this) {
            try {
                if (this.i) {
                    throw new IOException("closed");
                }
                int i = this.h;
                int i2 = settings.a;
                if ((i2 & 32) != 0) {
                    i = settings.b[5];
                }
                this.h = i;
                if (((i2 & 2) != 0 ? settings.b[1] : -1) != -1) {
                    Hpack.Writer writer = this.j;
                    int i3 = (i2 & 2) != 0 ? settings.b[1] : -1;
                    writer.getClass();
                    int iMin = Math.min(i3, 16384);
                    int i4 = writer.d;
                    if (i4 != iMin) {
                        if (iMin < i4) {
                            writer.b = Math.min(writer.b, iMin);
                        }
                        writer.c = true;
                        writer.d = iMin;
                        int i5 = writer.h;
                        if (iMin < i5) {
                            if (iMin == 0) {
                                Header[] headerArr = writer.e;
                                ArraysKt.t(0, headerArr.length, null, headerArr);
                                writer.f = writer.e.length - 1;
                                writer.g = 0;
                                writer.h = 0;
                            } else {
                                writer.a(i5 - iMin);
                            }
                        }
                    }
                }
                d(0, 0, 4, 1);
                this.f.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(boolean z, int i, Buffer buffer, int i2) {
        synchronized (this) {
            if (this.i) {
                throw new IOException("closed");
            }
            d(i, i2, 0, z ? 1 : 0);
            if (i2 > 0) {
                BufferedSink bufferedSink = this.f;
                buffer.getClass();
                bufferedSink.X0(buffer, i2);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.i = true;
            this.f.close();
        }
    }

    public final void d(int i, int i2, int i3, int i4) {
        if (i3 != 8) {
            Level level = Level.FINE;
            Logger logger = k;
            if (logger.isLoggable(level)) {
                logger.fine(Http2.b(false, i, i2, i3, i4));
            }
        }
        if (i2 > this.h) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.h + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            j.v(wa.e(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = _UtilCommonKt.a;
        BufferedSink bufferedSink = this.f;
        bufferedSink.getClass();
        bufferedSink.writeByte((i2 >>> 16) & 255);
        bufferedSink.writeByte((i2 >>> 8) & 255);
        bufferedSink.writeByte(i2 & 255);
        bufferedSink.writeByte(i3 & 255);
        bufferedSink.writeByte(i4 & 255);
        bufferedSink.writeInt(i & Integer.MAX_VALUE);
    }

    public final void e(int i, ErrorCode errorCode, byte[] bArr) {
        synchronized (this) {
            if (this.i) {
                throw new IOException("closed");
            }
            if (errorCode.f == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            d(0, bArr.length + 8, 7, 0);
            this.f.writeInt(i);
            this.f.writeInt(errorCode.f);
            if (bArr.length != 0) {
                this.f.write(bArr);
            }
            this.f.flush();
        }
    }

    public final void f(int i, ArrayList arrayList, boolean z) {
        synchronized (this) {
            if (this.i) {
                throw new IOException("closed");
            }
            this.j.d(arrayList);
            long j = this.g.g;
            long jMin = Math.min(this.h, j);
            int i2 = j == jMin ? 4 : 0;
            if (z) {
                i2 |= 1;
            }
            d(i, (int) jMin, 1, i2);
            this.f.X0(this.g, jMin);
            if (j > jMin) {
                long j2 = j - jMin;
                while (j2 > 0) {
                    long jMin2 = Math.min(this.h, j2);
                    j2 -= jMin2;
                    d(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                    this.f.X0(this.g, jMin2);
                }
            }
        }
    }

    public final void flush() {
        synchronized (this) {
            if (this.i) {
                throw new IOException("closed");
            }
            this.f.flush();
        }
    }

    public final void g(int i, int i2, boolean z) {
        synchronized (this) {
            if (this.i) {
                throw new IOException("closed");
            }
            d(0, 8, 6, z ? 1 : 0);
            this.f.writeInt(i);
            this.f.writeInt(i2);
            this.f.flush();
        }
    }

    public final void i(int i, ErrorCode errorCode) {
        synchronized (this) {
            if (this.i) {
                throw new IOException("closed");
            }
            if (errorCode.f == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            d(i, 4, 3, 0);
            this.f.writeInt(errorCode.f);
            this.f.flush();
        }
    }

    public final void k(long j, int i) {
        synchronized (this) {
            try {
                if (this.i) {
                    throw new IOException("closed");
                }
                if (j == 0 || j > 2147483647L) {
                    throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
                }
                Logger logger = k;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Http2.c(false, i, 4, j));
                }
                d(i, 4, 8, 0);
                this.f.writeInt((int) j);
                this.f.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
