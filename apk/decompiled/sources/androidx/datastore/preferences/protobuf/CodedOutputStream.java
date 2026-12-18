package androidx.datastore.preferences.protobuf;

import defpackage.h9;
import defpackage.j;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class CodedOutputStream extends ByteOutput {
    public static final Logger b = Logger.getLogger(CodedOutputStream.class.getName());
    public static final boolean c = UnsafeUtil.e;
    public CodedOutputStreamWriter a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class AbstractBufferedEncoder extends CodedOutputStream {
        public final byte[] d;
        public final int e;
        public int f;

        public AbstractBufferedEncoder(int i) {
            if (i < 0) {
                j.x("bufferSize must be >= 0");
                throw null;
            }
            byte[] bArr = new byte[Math.max(i, 20)];
            this.d = bArr;
            this.e = bArr.length;
        }

        public final void s0(byte b) {
            int i = this.f;
            this.f = i + 1;
            this.d[i] = b;
        }

        public final void t0(int i) {
            int i2 = this.f;
            int i3 = i2 + 1;
            this.f = i3;
            byte[] bArr = this.d;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.f = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.f = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        }

        public final void u0(long j) {
            int i = this.f;
            int i2 = i + 1;
            this.f = i2;
            byte[] bArr = this.d;
            bArr[i] = (byte) (j & 255);
            int i3 = i + 2;
            this.f = i3;
            bArr[i2] = (byte) ((j >> 8) & 255);
            int i4 = i + 3;
            this.f = i4;
            bArr[i3] = (byte) ((j >> 16) & 255);
            int i5 = i + 4;
            this.f = i5;
            bArr[i4] = (byte) (255 & (j >> 24));
            int i6 = i + 5;
            this.f = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.f = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.f = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.f = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        }

        public final void v0(int i, int i2) {
            w0((i << 3) | i2);
        }

        public final void w0(int i) {
            boolean z = CodedOutputStream.c;
            byte[] bArr = this.d;
            if (z) {
                while (true) {
                    int i2 = i & (-128);
                    int i3 = this.f;
                    if (i2 == 0) {
                        this.f = i3 + 1;
                        UnsafeUtil.m(bArr, i3, (byte) i);
                        return;
                    } else {
                        this.f = i3 + 1;
                        UnsafeUtil.m(bArr, i3, (byte) ((i | 128) & 255));
                        i >>>= 7;
                    }
                }
            } else {
                while (true) {
                    int i4 = i & (-128);
                    int i5 = this.f;
                    if (i4 == 0) {
                        this.f = i5 + 1;
                        bArr[i5] = (byte) i;
                        return;
                    } else {
                        this.f = i5 + 1;
                        bArr[i5] = (byte) ((i | 128) & 255);
                        i >>>= 7;
                    }
                }
            }
        }

        public final void x0(long j) {
            boolean z = CodedOutputStream.c;
            byte[] bArr = this.d;
            if (z) {
                while (true) {
                    long j2 = j & (-128);
                    int i = this.f;
                    if (j2 == 0) {
                        this.f = i + 1;
                        UnsafeUtil.m(bArr, i, (byte) j);
                        return;
                    } else {
                        this.f = i + 1;
                        UnsafeUtil.m(bArr, i, (byte) ((((int) j) | 128) & 255));
                        j >>>= 7;
                    }
                }
            } else {
                while (true) {
                    long j3 = j & (-128);
                    int i2 = this.f;
                    if (j3 == 0) {
                        this.f = i2 + 1;
                        bArr[i2] = (byte) j;
                        return;
                    } else {
                        this.f = i2 + 1;
                        bArr[i2] = (byte) ((((int) j) | 128) & 255);
                        j >>>= 7;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ArrayEncoder extends CodedOutputStream {
        public final byte[] d;
        public final int e;
        public int f;

        public ArrayEncoder(int i, byte[] bArr) {
            if (((bArr.length - i) | i) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i)));
            }
            this.d = bArr;
            this.f = 0;
            this.e = i;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void Q(ByteBuffer byteBuffer) throws OutOfSpaceException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.d, this.f, iRemaining);
                this.f += iRemaining;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(iRemaining)), e);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void R(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            s0(bArr, i, i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void b(int i, int i2) throws OutOfSpaceException {
            p0(i, 0);
            q0(i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void d(int i, int i2) throws OutOfSpaceException {
            p0(i, 5);
            g0(i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void d0(byte b) throws OutOfSpaceException {
            try {
                byte[] bArr = this.d;
                int i = this.f;
                this.f = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void e0(int i, byte[] bArr) throws OutOfSpaceException {
            q0(i);
            s0(bArr, 0, i);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void f0(ByteString byteString) throws OutOfSpaceException {
            q0(byteString.size());
            byteString.u(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void g0(int i) throws OutOfSpaceException {
            try {
                byte[] bArr = this.d;
                int i2 = this.f;
                int i3 = i2 + 1;
                this.f = i3;
                bArr[i2] = (byte) (i & 255);
                int i4 = i2 + 2;
                this.f = i4;
                bArr[i3] = (byte) ((i >> 8) & 255);
                int i5 = i2 + 3;
                this.f = i5;
                bArr[i4] = (byte) ((i >> 16) & 255);
                this.f = i2 + 4;
                bArr[i5] = (byte) ((i >> 24) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h(long j, int i) throws OutOfSpaceException {
            p0(i, 0);
            r0(j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h0(long j) throws OutOfSpaceException {
            try {
                byte[] bArr = this.d;
                int i = this.f;
                int i2 = i + 1;
                this.f = i2;
                bArr[i] = (byte) (((int) j) & 255);
                int i3 = i + 2;
                this.f = i3;
                bArr[i2] = (byte) (((int) (j >> 8)) & 255);
                int i4 = i + 3;
                this.f = i4;
                bArr[i3] = (byte) (((int) (j >> 16)) & 255);
                int i5 = i + 4;
                this.f = i5;
                bArr[i4] = (byte) (((int) (j >> 24)) & 255);
                int i6 = i + 5;
                this.f = i6;
                bArr[i5] = (byte) (((int) (j >> 32)) & 255);
                int i7 = i + 6;
                this.f = i7;
                bArr[i6] = (byte) (((int) (j >> 40)) & 255);
                int i8 = i + 7;
                this.f = i8;
                bArr[i7] = (byte) (((int) (j >> 48)) & 255);
                this.f = i + 8;
                bArr[i8] = (byte) (((int) (j >> 56)) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void i0(int i) throws OutOfSpaceException {
            if (i >= 0) {
                q0(i);
            } else {
                r0(i);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void j0(int i, MessageLite messageLite) throws OutOfSpaceException {
            p0(i, 2);
            l0(messageLite);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void k0(int i, MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            p0(i, 2);
            q0(((AbstractMessageLite) messageLite).j(schema));
            schema.g(messageLite, this.a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void l0(MessageLite messageLite) throws OutOfSpaceException {
            q0(messageLite.c());
            messageLite.h(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m(int i, String str) throws OutOfSpaceException {
            p0(i, 2);
            o0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m0(int i, MessageLite messageLite) throws OutOfSpaceException {
            p0(1, 3);
            b(2, i);
            j0(3, messageLite);
            p0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n(long j, int i) throws OutOfSpaceException {
            p0(i, 1);
            h0(j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n0(int i, ByteString byteString) throws OutOfSpaceException {
            p0(1, 3);
            b(2, i);
            x(3, byteString);
            p0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void o0(String str) throws OutOfSpaceException {
            int i = this.f;
            try {
                int iY = CodedOutputStream.Y(str.length() * 3);
                int iY2 = CodedOutputStream.Y(str.length());
                int i2 = this.e;
                byte[] bArr = this.d;
                if (iY2 != iY) {
                    q0(Utf8.d(str));
                    int i3 = this.f;
                    this.f = Utf8.a.d(str, bArr, i3, i2 - i3);
                    return;
                }
                int i4 = i + iY2;
                this.f = i4;
                int iD = Utf8.a.d(str, bArr, i4, i2 - i4);
                this.f = i;
                q0((iD - i) - iY2);
                this.f = iD;
            } catch (Utf8.UnpairedSurrogateException e) {
                this.f = i;
                c0(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void p0(int i, int i2) throws OutOfSpaceException {
            q0((i << 3) | i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void q(int i, boolean z) throws OutOfSpaceException {
            p0(i, 0);
            d0(z ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void q0(int i) throws OutOfSpaceException {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.f;
                byte[] bArr = this.d;
                if (i2 == 0) {
                    this.f = i3 + 1;
                    bArr[i3] = (byte) i;
                    return;
                } else {
                    try {
                        this.f = i3 + 1;
                        bArr[i3] = (byte) ((i | 128) & 255);
                        i >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                    }
                }
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void r0(long j) throws OutOfSpaceException {
            boolean z = CodedOutputStream.c;
            int i = this.e;
            byte[] bArr = this.d;
            if (!z || i - this.f < 10) {
                while (true) {
                    long j2 = j & (-128);
                    int i2 = this.f;
                    if (j2 == 0) {
                        this.f = i2 + 1;
                        bArr[i2] = (byte) j;
                        return;
                    } else {
                        try {
                            this.f = i2 + 1;
                            bArr[i2] = (byte) ((((int) j) | 128) & 255);
                            j >>>= 7;
                        } catch (IndexOutOfBoundsException e) {
                            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(i), 1), e);
                        }
                    }
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(i), 1), e);
                }
            }
            while (true) {
                long j3 = j & (-128);
                int i3 = this.f;
                if (j3 == 0) {
                    this.f = i3 + 1;
                    UnsafeUtil.m(bArr, i3, (byte) j);
                    return;
                } else {
                    this.f = i3 + 1;
                    UnsafeUtil.m(bArr, i3, (byte) ((((int) j) | 128) & 255));
                    j >>>= 7;
                }
            }
        }

        public final void s0(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            try {
                System.arraycopy(bArr, i, this.d, this.f, i2);
                this.f += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void t(int i, int i2) throws OutOfSpaceException {
            p0(i, 0);
            i0(i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void x(int i, ByteString byteString) throws OutOfSpaceException {
            p0(i, 2);
            f0(byteString);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ByteOutputEncoder extends AbstractBufferedEncoder {
        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void Q(ByteBuffer byteBuffer) {
            if (this.f > 0) {
                throw null;
            }
            byteBuffer.remaining();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void R(byte[] bArr, int i, int i2) {
            if (this.f > 0) {
                throw null;
            }
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void b(int i, int i2) {
            y0(20);
            v0(i, 0);
            w0(i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void d(int i, int i2) {
            y0(14);
            v0(i, 5);
            t0(i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void d0(byte b) {
            if (this.f == this.e) {
                throw null;
            }
            s0(b);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void e0(int i, byte[] bArr) {
            q0(i);
            if (this.f > 0) {
                throw null;
            }
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void f0(ByteString byteString) {
            q0(byteString.size());
            byteString.u(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void g0(int i) {
            y0(4);
            t0(i);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h(long j, int i) {
            y0(20);
            v0(i, 0);
            x0(j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h0(long j) {
            y0(8);
            u0(j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void i0(int i) {
            if (i >= 0) {
                q0(i);
            } else {
                r0(i);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void j0(int i, MessageLite messageLite) {
            p0(i, 2);
            l0(messageLite);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void k0(int i, MessageLite messageLite, Schema schema) {
            p0(i, 2);
            q0(((AbstractMessageLite) messageLite).j(schema));
            schema.g(messageLite, this.a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void l0(MessageLite messageLite) {
            q0(messageLite.c());
            messageLite.h(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m(int i, String str) throws OutOfSpaceException {
            p0(i, 2);
            o0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m0(int i, MessageLite messageLite) {
            p0(1, 3);
            b(2, i);
            j0(3, messageLite);
            p0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n(long j, int i) {
            y0(18);
            v0(i, 1);
            u0(j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n0(int i, ByteString byteString) {
            p0(1, 3);
            b(2, i);
            x(3, byteString);
            p0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void o0(String str) throws OutOfSpaceException {
            int length = str.length() * 3;
            int iY = CodedOutputStream.Y(length);
            int i = iY + length;
            int i2 = this.e;
            if (i > i2) {
                q0(Utf8.a.d(str, new byte[length], 0, length));
                if (this.f > 0) {
                    throw null;
                }
                throw null;
            }
            int i3 = this.f;
            if (i > i2 - i3) {
                throw null;
            }
            try {
                int iY2 = CodedOutputStream.Y(str.length());
                byte[] bArr = this.d;
                if (iY2 != iY) {
                    int iD = Utf8.d(str);
                    w0(iD);
                    this.f = Utf8.a.d(str, bArr, this.f, iD);
                    return;
                }
                int i4 = i3 + iY2;
                this.f = i4;
                int iD2 = Utf8.a.d(str, bArr, i4, i2 - i4);
                this.f = i3;
                w0((iD2 - i3) - iY2);
                this.f = iD2;
            } catch (Utf8.UnpairedSurrogateException e) {
                this.f = i3;
                c0(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void p0(int i, int i2) {
            q0((i << 3) | i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void q(int i, boolean z) {
            y0(11);
            v0(i, 0);
            s0(z ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void q0(int i) {
            y0(5);
            w0(i);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void r0(long j) {
            y0(10);
            x0(j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void t(int i, int i2) {
            y0(20);
            v0(i, 0);
            if (i2 >= 0) {
                w0(i2);
            } else {
                x0(i2);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void x(int i, ByteString byteString) {
            p0(i, 2);
            f0(byteString);
        }

        public final void y0(int i) {
            if (this.e - this.f < i) {
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class HeapNioEncoder extends ArrayEncoder {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class OutputStreamEncoder extends AbstractBufferedEncoder {
        public final OutputStream g;

        public OutputStreamEncoder(OutputStream outputStream, int i) {
            super(i);
            if (outputStream != null) {
                this.g = outputStream;
            } else {
                h9.l("out");
                throw null;
            }
        }

        public final void A0(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.f;
            int i4 = this.e;
            int i5 = i4 - i3;
            byte[] bArr2 = this.d;
            if (i5 >= i2) {
                System.arraycopy(bArr, i, bArr2, i3, i2);
                this.f += i2;
                return;
            }
            System.arraycopy(bArr, i, bArr2, i3, i5);
            int i6 = i + i5;
            int i7 = i2 - i5;
            this.f = i4;
            y0();
            if (i7 > i4) {
                this.g.write(bArr, i6, i7);
            } else {
                System.arraycopy(bArr, i6, bArr2, 0, i7);
                this.f = i7;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void Q(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i = this.f;
            int i2 = this.e;
            int i3 = i2 - i;
            byte[] bArr = this.d;
            if (i3 >= iRemaining) {
                byteBuffer.get(bArr, i, iRemaining);
                this.f += iRemaining;
                return;
            }
            byteBuffer.get(bArr, i, i3);
            int i4 = iRemaining - i3;
            this.f = i2;
            y0();
            while (i4 > i2) {
                byteBuffer.get(bArr, 0, i2);
                this.g.write(bArr, 0, i2);
                i4 -= i2;
            }
            byteBuffer.get(bArr, 0, i4);
            this.f = i4;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void R(byte[] bArr, int i, int i2) throws IOException {
            A0(bArr, i, i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void b(int i, int i2) throws IOException {
            z0(20);
            v0(i, 0);
            w0(i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void d(int i, int i2) throws IOException {
            z0(14);
            v0(i, 5);
            t0(i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void d0(byte b) throws IOException {
            if (this.f == this.e) {
                y0();
            }
            s0(b);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void e0(int i, byte[] bArr) throws IOException {
            q0(i);
            A0(bArr, 0, i);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void f0(ByteString byteString) throws IOException {
            q0(byteString.size());
            byteString.u(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void g0(int i) throws IOException {
            z0(4);
            t0(i);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h(long j, int i) throws IOException {
            z0(20);
            v0(i, 0);
            x0(j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h0(long j) throws IOException {
            z0(8);
            u0(j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void i0(int i) throws IOException {
            if (i >= 0) {
                q0(i);
            } else {
                r0(i);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void j0(int i, MessageLite messageLite) throws IOException {
            p0(i, 2);
            l0(messageLite);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void k0(int i, MessageLite messageLite, Schema schema) throws IOException {
            p0(i, 2);
            q0(((AbstractMessageLite) messageLite).j(schema));
            schema.g(messageLite, this.a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void l0(MessageLite messageLite) throws IOException {
            q0(messageLite.c());
            messageLite.h(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m(int i, String str) throws IOException {
            p0(i, 2);
            o0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m0(int i, MessageLite messageLite) throws IOException {
            p0(1, 3);
            b(2, i);
            j0(3, messageLite);
            p0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n(long j, int i) throws IOException {
            z0(18);
            v0(i, 1);
            u0(j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n0(int i, ByteString byteString) throws IOException {
            p0(1, 3);
            b(2, i);
            x(3, byteString);
            p0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void o0(String str) throws IOException {
            try {
                int length = str.length() * 3;
                int iY = CodedOutputStream.Y(length);
                int i = iY + length;
                int i2 = this.e;
                if (i > i2) {
                    byte[] bArr = new byte[length];
                    int iD = Utf8.a.d(str, bArr, 0, length);
                    q0(iD);
                    A0(bArr, 0, iD);
                    return;
                }
                if (i > i2 - this.f) {
                    y0();
                }
                int iY2 = CodedOutputStream.Y(str.length());
                int i3 = this.f;
                byte[] bArr2 = this.d;
                try {
                    try {
                        if (iY2 == iY) {
                            int i4 = i3 + iY2;
                            this.f = i4;
                            int iD2 = Utf8.a.d(str, bArr2, i4, i2 - i4);
                            this.f = i3;
                            w0((iD2 - i3) - iY2);
                            this.f = iD2;
                        } else {
                            int iD3 = Utf8.d(str);
                            w0(iD3);
                            this.f = Utf8.a.d(str, bArr2, this.f, iD3);
                        }
                    } catch (Utf8.UnpairedSurrogateException e) {
                        this.f = i3;
                        throw e;
                    }
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new OutOfSpaceException(e2);
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                c0(str, e3);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void p0(int i, int i2) throws IOException {
            q0((i << 3) | i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void q(int i, boolean z) throws IOException {
            z0(11);
            v0(i, 0);
            s0(z ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void q0(int i) throws IOException {
            z0(5);
            w0(i);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void r0(long j) throws IOException {
            z0(10);
            x0(j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void t(int i, int i2) throws IOException {
            z0(20);
            v0(i, 0);
            if (i2 >= 0) {
                w0(i2);
            } else {
                x0(i2);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void x(int i, ByteString byteString) throws IOException {
            p0(i, 2);
            f0(byteString);
        }

        public final void y0() throws IOException {
            this.g.write(this.d, 0, this.f);
            this.f = 0;
        }

        public final void z0(int i) throws IOException {
            if (this.e - this.f < i) {
                y0();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SafeDirectNioEncoder extends CodedOutputStream {
        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void Q(ByteBuffer byteBuffer) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void R(byte[] bArr, int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void b(int i, int i2) {
            p0(i, 0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void d(int i, int i2) {
            p0(i, 5);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void d0(byte b) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void e0(int i, byte[] bArr) {
            q0(i);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void f0(ByteString byteString) {
            q0(byteString.size());
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void g0(int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h(long j, int i) {
            p0(i, 0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h0(long j) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void i0(int i) {
            if (i >= 0) {
                q0(i);
                throw null;
            }
            r0(i);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void j0(int i, MessageLite messageLite) {
            p0(i, 2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void k0(int i, MessageLite messageLite, Schema schema) {
            p0(i, 2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void l0(MessageLite messageLite) {
            q0(messageLite.c());
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m(int i, String str) {
            p0(i, 2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m0(int i, MessageLite messageLite) {
            p0(1, 3);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n(long j, int i) {
            p0(i, 1);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n0(int i, ByteString byteString) {
            p0(1, 3);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void o0(String str) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void p0(int i, int i2) {
            q0((i << 3) | i2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void q(int i, boolean z) {
            p0(i, 0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void q0(int i) {
            if ((i & (-128)) != 0) {
                throw null;
            }
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void r0(long j) {
            if ((j & (-128)) != 0) {
                throw null;
            }
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void t(int i, int i2) {
            p0(i, 0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void x(int i, ByteString byteString) {
            p0(i, 2);
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class UnsafeDirectNioEncoder extends CodedOutputStream {
        public long d;

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void Q(ByteBuffer byteBuffer) throws OutOfSpaceException {
            try {
                byteBuffer.remaining();
                throw null;
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(e);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void R(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            s0(bArr, i, i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void b(int i, int i2) throws OutOfSpaceException {
            p0(i, 0);
            q0(i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void d(int i, int i2) throws OutOfSpaceException {
            p0(i, 5);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void d0(byte b) throws OutOfSpaceException {
            long j = this.d;
            if (j >= 0) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(j), 0L, 1));
            }
            this.d = 1 + j;
            UnsafeUtil.l(j, b);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void e0(int i, byte[] bArr) throws OutOfSpaceException {
            q0(i);
            s0(bArr, 0, i);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void f0(ByteString byteString) throws OutOfSpaceException {
            q0(byteString.size());
            byteString.u(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void g0(int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h(long j, int i) throws OutOfSpaceException {
            p0(i, 0);
            r0(j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h0(long j) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void i0(int i) throws OutOfSpaceException {
            if (i >= 0) {
                q0(i);
            } else {
                r0(i);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void j0(int i, MessageLite messageLite) throws OutOfSpaceException {
            p0(i, 2);
            l0(messageLite);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void k0(int i, MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            p0(i, 2);
            q0(((AbstractMessageLite) messageLite).j(schema));
            schema.g(messageLite, this.a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void l0(MessageLite messageLite) throws OutOfSpaceException {
            q0(messageLite.c());
            messageLite.h(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m(int i, String str) throws OutOfSpaceException {
            p0(i, 2);
            o0(str);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void m0(int i, MessageLite messageLite) throws OutOfSpaceException {
            p0(1, 3);
            b(2, i);
            j0(3, messageLite);
            p0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n(long j, int i) throws OutOfSpaceException {
            p0(i, 1);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n0(int i, ByteString byteString) throws OutOfSpaceException {
            p0(1, 3);
            b(2, i);
            x(3, byteString);
            p0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void o0(String str) throws OutOfSpaceException {
            long j = this.d;
            try {
                if (CodedOutputStream.Y(str.length()) == CodedOutputStream.Y(str.length() * 3)) {
                    throw null;
                }
                q0(Utf8.d(str));
                throw null;
            } catch (Utf8.UnpairedSurrogateException unused) {
                this.d = j;
                throw null;
            } catch (IllegalArgumentException e) {
                throw new OutOfSpaceException(e);
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void p0(int i, int i2) throws OutOfSpaceException {
            q0((i << 3) | i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void q(int i, boolean z) throws OutOfSpaceException {
            p0(i, 0);
            d0(z ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void q0(int i) throws OutOfSpaceException {
            if (this.d <= 0) {
                while (true) {
                    int i2 = i & (-128);
                    long j = this.d;
                    if (i2 == 0) {
                        this.d = 1 + j;
                        UnsafeUtil.l(j, (byte) i);
                        return;
                    } else {
                        this.d = j + 1;
                        UnsafeUtil.l(j, (byte) ((i | 128) & 255));
                        i >>>= 7;
                    }
                }
            } else {
                while (true) {
                    long j2 = this.d;
                    if (j2 >= 0) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(j2), 0L, 1));
                    }
                    if ((i & (-128)) == 0) {
                        this.d = 1 + j2;
                        UnsafeUtil.l(j2, (byte) i);
                        return;
                    } else {
                        this.d = j2 + 1;
                        UnsafeUtil.l(j2, (byte) ((i | 128) & 255));
                        i >>>= 7;
                    }
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void r0(long j) throws OutOfSpaceException {
            if (this.d <= 0) {
                while (true) {
                    long j2 = j & (-128);
                    long j3 = this.d;
                    if (j2 == 0) {
                        this.d = 1 + j3;
                        UnsafeUtil.l(j3, (byte) j);
                        return;
                    } else {
                        this.d = j3 + 1;
                        UnsafeUtil.l(j3, (byte) ((((int) j) | 128) & 255));
                        j >>>= 7;
                    }
                }
            } else {
                while (true) {
                    long j4 = this.d;
                    if (j4 >= 0) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(j4), 0L, 1));
                    }
                    if ((j & (-128)) == 0) {
                        this.d = 1 + j4;
                        UnsafeUtil.l(j4, (byte) j);
                        return;
                    } else {
                        this.d = j4 + 1;
                        UnsafeUtil.l(j4, (byte) ((((int) j) | 128) & 255));
                        j >>>= 7;
                    }
                }
            }
        }

        public final void s0(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            if (bArr != null && i >= 0 && i2 >= 0 && bArr.length - i2 >= i) {
                long j = i2;
                long j2 = 0 - j;
                long j3 = this.d;
                if (j2 >= j3) {
                    UnsafeUtil.c.d(bArr, i, j3, j);
                    this.d += j;
                    return;
                }
            }
            if (bArr != null) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.d), 0L, Integer.valueOf(i2)));
            }
            h9.l("value");
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void t(int i, int i2) throws OutOfSpaceException {
            p0(i, 0);
            i0(i2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void x(int i, ByteString byteString) throws OutOfSpaceException {
            p0(i, 2);
            f0(byteString);
        }
    }

    public static int S(int i, ByteString byteString) {
        int iX = X(i);
        int size = byteString.size();
        return Y(size) + size + iX;
    }

    public static int T(LazyFieldLite lazyFieldLite) {
        int iC;
        if (lazyFieldLite.b != null) {
            iC = lazyFieldLite.b.size();
        } else {
            iC = lazyFieldLite.a != null ? lazyFieldLite.a.c() : 0;
        }
        return Y(iC) + iC;
    }

    public static int U(int i) {
        return Y(a0(i));
    }

    public static int V(long j) {
        return Z(b0(j));
    }

    public static int W(String str) {
        int length;
        try {
            length = Utf8.d(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(Internal.a).length;
        }
        return Y(length) + length;
    }

    public static int X(int i) {
        return Y(i << 3);
    }

    public static int Y(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int Z(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int a0(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static long b0(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public abstract void b(int i, int i2);

    public final void c0(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws OutOfSpaceException {
        b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(Internal.a);
        try {
            q0(bytes.length);
            R(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new OutOfSpaceException(e);
        }
    }

    public abstract void d(int i, int i2);

    public abstract void d0(byte b2);

    public abstract void e0(int i, byte[] bArr);

    public abstract void f0(ByteString byteString);

    public abstract void g0(int i);

    public abstract void h(long j, int i);

    public abstract void h0(long j);

    public abstract void i0(int i);

    public abstract void j0(int i, MessageLite messageLite);

    public abstract void k0(int i, MessageLite messageLite, Schema schema);

    public abstract void l0(MessageLite messageLite);

    public abstract void m(int i, String str);

    public abstract void m0(int i, MessageLite messageLite);

    public abstract void n(long j, int i);

    public abstract void n0(int i, ByteString byteString);

    public abstract void o0(String str);

    public abstract void p0(int i, int i2);

    public abstract void q(int i, boolean z);

    public abstract void q0(int i);

    public abstract void r0(long j);

    public abstract void t(int i, int i2);

    public abstract void x(int i, ByteString byteString);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class OutOfSpaceException extends IOException {
        public OutOfSpaceException(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str));
        }

        public OutOfSpaceException(RuntimeException runtimeException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", runtimeException);
        }

        public OutOfSpaceException(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
        }
    }
}
