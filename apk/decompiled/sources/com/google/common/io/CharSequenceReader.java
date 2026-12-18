package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import defpackage.j;
import defpackage.y5;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
final class CharSequenceReader extends Reader {
    public String f;
    public int g;
    public int h;

    public final void a() throws IOException {
        if (this.f != null) {
            return;
        }
        y5.j("reader closed");
    }

    public final int c() {
        Objects.requireNonNull(this.f);
        return this.f.length() - this.g;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f = null;
    }

    @Override // java.io.Reader
    public final synchronized void mark(int i) {
        Preconditions.b(i, "readAheadLimit (%s) may not be negative", i >= 0);
        a();
        this.h = this.g;
    }

    @Override // java.io.Reader
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public final synchronized int read(char[] cArr, int i, int i2) {
        Preconditions.j(i, i + i2, cArr.length);
        a();
        Objects.requireNonNull(this.f);
        if (!(c() > 0)) {
            return -1;
        }
        int iMin = Math.min(i2, c());
        for (int i3 = 0; i3 < iMin; i3++) {
            String str = this.f;
            int i4 = this.g;
            this.g = i4 + 1;
            cArr[i + i3] = str.charAt(i4);
        }
        return iMin;
    }

    @Override // java.io.Reader
    public final synchronized boolean ready() {
        a();
        return true;
    }

    @Override // java.io.Reader
    public final synchronized void reset() {
        a();
        this.g = this.h;
    }

    @Override // java.io.Reader
    public final synchronized long skip(long j) {
        int iMin;
        if (!(j >= 0)) {
            j.x(Strings.b("n (%s) may not be negative", Long.valueOf(j)));
        }
        a();
        iMin = (int) Math.min(c(), j);
        this.g += iMin;
        return iMin;
    }

    @Override // java.io.Reader
    public final synchronized int read() {
        int iCharAt;
        a();
        Objects.requireNonNull(this.f);
        if (c() > 0) {
            String str = this.f;
            int i = this.g;
            this.g = i + 1;
            iCharAt = str.charAt(i);
        } else {
            iCharAt = -1;
        }
        return iCharAt;
    }

    @Override // java.io.Reader, java.lang.Readable
    public final synchronized int read(CharBuffer charBuffer) {
        charBuffer.getClass();
        a();
        Objects.requireNonNull(this.f);
        if (!(c() > 0)) {
            return -1;
        }
        int iMin = Math.min(charBuffer.remaining(), c());
        for (int i = 0; i < iMin; i++) {
            String str = this.f;
            int i2 = this.g;
            this.g = i2 + 1;
            charBuffer.put(str.charAt(i2));
        }
        return iMin;
    }
}
