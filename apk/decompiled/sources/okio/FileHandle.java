package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lokio/FileHandle;", "Ljava/io/Closeable;", "Lokio/Closeable;", "FileHandleSink", "FileHandleSource", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class FileHandle implements Closeable {
    public final boolean f;
    public boolean g;
    public int h;
    public final ReentrantLock i = new ReentrantLock();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/FileHandle$FileHandleSink;", "Lokio/Sink;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class FileHandleSink implements Sink {
        public long f;
        public boolean g;

        @Override // okio.Sink
        public final void X0(Buffer buffer, long j) {
            buffer.getClass();
            if (!this.g) {
                throw null;
            }
            throw new IllegalStateException("closed");
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.g) {
                return;
            }
            this.g = true;
            throw null;
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() {
            if (!this.g) {
                throw null;
            }
            throw new IllegalStateException("closed");
        }

        @Override // okio.Sink
        public final Timeout q() {
            return Timeout.d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/FileHandle$FileHandleSource;", "Lokio/Source;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class FileHandleSource implements Source {
        public final FileHandle f;
        public long g;
        public boolean h;

        public FileHandleSource(FileHandle fileHandle, long j) {
            this.f = fileHandle;
            this.g = j;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.h) {
                return;
            }
            this.h = true;
            FileHandle fileHandle = this.f;
            ReentrantLock reentrantLock = fileHandle.i;
            reentrantLock.lock();
            try {
                int i = fileHandle.h - 1;
                fileHandle.h = i;
                if (i == 0 && fileHandle.g) {
                    reentrantLock.unlock();
                    fileHandle.a();
                }
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // okio.Source
        public final long p1(Buffer buffer, long j) {
            long j2;
            long j3;
            buffer.getClass();
            if (this.h) {
                j.m("closed");
                return 0L;
            }
            long j4 = this.g;
            if (j < 0) {
                j.v(e3.f(j, "byteCount < 0: "));
                return 0L;
            }
            long j5 = j + j4;
            long j6 = j4;
            while (true) {
                if (j6 < j5) {
                    Segment segmentB0 = buffer.b0(1);
                    byte[] bArr = segmentB0.a;
                    int i = segmentB0.c;
                    j2 = -1;
                    int iD = this.f.d(j6, bArr, i, (int) Math.min(j5 - j6, 8192 - i));
                    if (iD == -1) {
                        if (segmentB0.b == segmentB0.c) {
                            buffer.f = segmentB0.a();
                            SegmentPool.a(segmentB0);
                        }
                        if (j4 == j6) {
                            j3 = -1;
                            break;
                        }
                    } else {
                        segmentB0.c += iD;
                        long j7 = iD;
                        j6 += j7;
                        buffer.g += j7;
                    }
                } else {
                    j2 = -1;
                }
                j3 = j6 - j4;
                break;
            }
            if (j3 != j2) {
                this.g += j3;
            }
            return j3;
        }

        @Override // okio.Source
        public final Timeout q() {
            return Timeout.d;
        }
    }

    public FileHandle(boolean z) {
        this.f = z;
    }

    public abstract void a();

    public abstract void c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.i;
        reentrantLock.lock();
        try {
            if (this.g) {
                reentrantLock.unlock();
                return;
            }
            this.g = true;
            if (this.h != 0) {
                reentrantLock.unlock();
            } else {
                reentrantLock.unlock();
                a();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public abstract int d(long j, byte[] bArr, int i, int i2);

    public abstract long e();

    public abstract void f(long j, byte[] bArr, int i, int i2);

    public final void flush() {
        if (!this.f) {
            j.m("file handle is read-only");
            return;
        }
        ReentrantLock reentrantLock = this.i;
        reentrantLock.lock();
        try {
            if (this.g) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            c();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Source g(long j) {
        ReentrantLock reentrantLock = this.i;
        reentrantLock.lock();
        try {
            if (this.g) {
                throw new IllegalStateException("closed");
            }
            this.h++;
            reentrantLock.unlock();
            return new FileHandleSource(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        ReentrantLock reentrantLock = this.i;
        reentrantLock.lock();
        try {
            if (this.g) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            return e();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
