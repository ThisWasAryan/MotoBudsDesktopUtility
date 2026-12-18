package com.android.volley.toolbox;

import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class PoolingByteArrayOutputStream extends ByteArrayOutputStream {
    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    public final void finalize() {
        throw null;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i) {
        if (((ByteArrayOutputStream) this).count + 1 > ((ByteArrayOutputStream) this).buf.length) {
            throw null;
        }
        super.write(i);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        if (((ByteArrayOutputStream) this).count + i2 <= ((ByteArrayOutputStream) this).buf.length) {
            super.write(bArr, i, i2);
        } else {
            throw null;
        }
    }
}
