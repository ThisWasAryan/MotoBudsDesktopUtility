package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CoderResult;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
final class ReaderInputStream extends InputStream {
    public CharBuffer f;
    public ByteBuffer g;
    public boolean h;
    public boolean i;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws CharacterCodingException {
        Preconditions.j(i, i + i2, bArr.length);
        if (i2 == 0) {
            return 0;
        }
        int i3 = 0;
        while (true) {
            if (this.h) {
                int iMin = Math.min(i2 - i3, this.g.remaining());
                this.g.get(bArr, i + i3, iMin);
                i3 += iMin;
                if (i3 == i2 || this.i) {
                    break;
                }
                this.h = false;
                this.g.clear();
            }
            while (true) {
                if (!this.i) {
                    throw null;
                }
                CoderResult coderResult = CoderResult.UNDERFLOW;
                if (coderResult.isOverflow()) {
                    break;
                }
                if (coderResult.isUnderflow()) {
                    CharBuffer charBuffer = this.f;
                    if (charBuffer.capacity() - charBuffer.limit() == 0) {
                        int iPosition = this.f.position();
                        CharBuffer charBuffer2 = this.f;
                        if (iPosition > 0) {
                            charBuffer2.compact().flip();
                        } else {
                            CharBuffer charBufferWrap = CharBuffer.wrap(Arrays.copyOf(charBuffer2.array(), charBuffer2.capacity() * 2));
                            charBufferWrap.position(charBuffer2.position());
                            charBufferWrap.limit(charBuffer2.limit());
                            this.f = charBufferWrap;
                        }
                    }
                    this.f.limit();
                    this.f.array();
                    CharBuffer charBuffer3 = this.f;
                    charBuffer3.capacity();
                    charBuffer3.limit();
                    throw null;
                }
                if (coderResult.isError()) {
                    coderResult.throwException();
                    return 0;
                }
            }
            this.g.flip();
            if (this.g.remaining() == 0) {
                this.g = ByteBuffer.allocate(this.g.capacity() * 2);
            } else {
                this.h = true;
            }
        }
        if (i3 > 0) {
            return i3;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (read(null) != 1) {
            return -1;
        }
        throw null;
    }
}
