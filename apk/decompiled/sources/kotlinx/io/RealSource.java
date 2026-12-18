package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/io/RealSource;", "Lkotlinx/io/Source;", "kotlinx-io-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealSource implements Source {
    public final PeekSource f;
    public boolean g;
    public final Buffer h = new Buffer();

    public RealSource(PeekSource peekSource) {
        this.f = peekSource;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws EOFException {
        if (this.g) {
            return;
        }
        this.g = true;
        this.f.j = true;
        Buffer buffer = this.h;
        buffer.skip(buffer.h);
    }

    @Override // kotlinx.io.Source
    public final int e0(byte[] bArr, int i, int i2) {
        bArr.getClass();
        _UtilKt.a(bArr.length, i, i2);
        Buffer buffer = this.h;
        if (buffer.h == 0 && this.f.w0(buffer, 8192L) == -1) {
            return -1;
        }
        return buffer.e0(bArr, i, ((int) Math.min(i2 - i, buffer.h)) + i);
    }

    @Override // kotlinx.io.Source, kotlinx.io.Sink
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Buffer getH() {
        return this.h;
    }

    @Override // kotlinx.io.Source
    public final boolean o() {
        if (this.g) {
            j.m("Source is closed.");
            return false;
        }
        Buffer buffer = this.h;
        return buffer.o() && this.f.w0(buffer, 8192L) == -1;
    }

    @Override // kotlinx.io.Source
    public final RealSource peek() {
        if (!this.g) {
            return new RealSource(new PeekSource(this));
        }
        j.m("Source is closed.");
        return null;
    }

    @Override // kotlinx.io.Source
    public final byte readByte() throws EOFException {
        z(1L);
        return this.h.readByte();
    }

    @Override // kotlinx.io.Source
    public final boolean t(long j) {
        Buffer buffer;
        if (this.g) {
            j.m("Source is closed.");
            return false;
        }
        if (j < 0) {
            j.v(e3.f(j, "byteCount: "));
            return false;
        }
        do {
            buffer = this.h;
            if (buffer.h >= j) {
                return true;
            }
        } while (this.f.w0(buffer, 8192L) != -1);
        return false;
    }

    public final String toString() {
        return "buffered(" + this.f + ')';
    }

    @Override // kotlinx.io.RawSource
    public final long w0(Buffer buffer, long j) {
        if (this.g) {
            j.m("Source is closed.");
            return 0L;
        }
        if (j < 0) {
            j.v(e3.f(j, "byteCount: "));
            return 0L;
        }
        Buffer buffer2 = this.h;
        if (buffer2.h == 0 && this.f.w0(buffer2, 8192L) == -1) {
            return -1L;
        }
        return buffer2.w0(buffer, Math.min(j, buffer2.h));
    }

    @Override // kotlinx.io.Source
    public final void z(long j) throws EOFException {
        if (!t(j)) {
            throw new EOFException(wa.f(j, "Source doesn't contain required number of bytes (", ")."));
        }
    }
}
