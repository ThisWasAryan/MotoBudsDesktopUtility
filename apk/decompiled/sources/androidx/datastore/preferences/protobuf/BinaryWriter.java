package androidx.datastore.preferences.protobuf;

import defpackage.j;
import defpackage.y5;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
abstract class BinaryWriter extends ByteOutput implements Writer {
    public int a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.BinaryWriter$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.l.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.v.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.w.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.x.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.y.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.t.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.k.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.i.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.h.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.r.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.u.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SafeDirectWriter extends BinaryWriter {
        public int b;

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void F(int i) {
            c0(i, 4);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void N(int i, int i2) {
            U(10);
            a0(i2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void P(int i, Object obj, Schema schema) {
            c0(i, 4);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void Q(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            int i = this.b;
            if (i + 1 >= iRemaining) {
                this.b = i - iRemaining;
                throw null;
            }
            this.a += iRemaining;
            Internal.a(byteBuffer, "buffer");
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void R(byte[] bArr, int i, int i2) {
            int i3 = this.b;
            if (i3 + 1 >= i2) {
                this.b = i3 - i2;
                throw null;
            }
            this.a += i2;
            if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
                throw null;
            }
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final int T() {
            return (0 - this.b) + this.a;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void U(int i) {
            if (this.b + 1 >= i) {
                return;
            }
            Math.max(i, 0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void V(boolean z) {
            this.b--;
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void W(int i) {
            this.b -= 4;
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void X(long j) {
            this.b -= 8;
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void Y(int i) {
            if (i < 0) {
                e0(i);
            } else {
                d0(i);
                throw null;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void a0(int i) {
            d0(CodedOutputStream.a0(i));
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void b(int i, int i2) {
            U(10);
            d0(i2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void b0(long j) {
            e0(CodedOutputStream.b0(j));
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void c0(int i, int i2) {
            d0((i << 3) | i2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void d(int i, int i2) {
            U(9);
            W(i2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void d0(int i) {
            if ((i & (-128)) == 0) {
                this.b--;
                throw null;
            }
            if ((i & (-16384)) == 0) {
                h0(i);
                throw null;
            }
            if (((-2097152) & i) == 0) {
                g0(i);
                throw null;
            }
            if (((-268435456) & i) == 0) {
                f0(i);
                throw null;
            }
            this.b--;
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void e(long j, int i) {
            U(15);
            b0(j);
            c0(i, 0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void e0(long j) {
            switch (BinaryWriter.S(j)) {
                case 1:
                    this.b--;
                    throw null;
                case 2:
                    h0((int) j);
                    throw null;
                case 3:
                    g0((int) j);
                    throw null;
                case 4:
                    f0((int) j);
                    throw null;
                case 5:
                    this.b -= 5;
                    throw null;
                case 6:
                    this.b -= 6;
                    throw null;
                case 7:
                    this.b -= 7;
                    throw null;
                case 8:
                    this.b -= 8;
                    throw null;
                case 9:
                    this.b--;
                    throw null;
                case 10:
                    this.b--;
                    throw null;
                default:
                    return;
            }
        }

        public final void f0(int i) {
            this.b -= 4;
            throw null;
        }

        public final void g0(int i) {
            this.b -= 3;
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void h(long j, int i) {
            U(15);
            e0(j);
            c0(i, 0);
            throw null;
        }

        public final void h0(int i) {
            this.b -= 2;
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void m(int i, String str) {
            int i2;
            int i3;
            int i4;
            int iT = T();
            U(str.length());
            int length = str.length();
            int i5 = length - 1;
            this.b -= i5;
            if (i5 >= 0 && str.charAt(i5) < 128) {
                throw null;
            }
            int i6 = this.b;
            if (i5 != -1) {
                this.b = i6 + i5;
                while (i5 >= 0) {
                    char cCharAt = str.charAt(i5);
                    if (cCharAt < 128 && (i4 = this.b) >= 0) {
                        this.b = i4 - 1;
                        throw null;
                    }
                    if (cCharAt < 2048 && (i3 = this.b) > 0) {
                        this.b = i3 - 1;
                        throw null;
                    }
                    if ((cCharAt < 55296 || 57343 < cCharAt) && (i2 = this.b) > 1) {
                        this.b = i2 - 1;
                        throw null;
                    }
                    if (this.b > 2) {
                        if (i5 != 0) {
                            char cCharAt2 = str.charAt(length - 2);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt)) {
                                Character.toCodePoint(cCharAt2, cCharAt);
                                this.b--;
                                throw null;
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 2, i5);
                    }
                    U(i5);
                }
            } else {
                this.b = i6 - 1;
            }
            int iT2 = T() - iT;
            U(10);
            d0(iT2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void n(long j, int i) {
            U(13);
            X(j);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void o(int i, Object obj) {
            int iT = T();
            Protobuf protobuf = Protobuf.c;
            protobuf.getClass();
            protobuf.a(obj.getClass()).g(obj, this);
            int iT2 = T() - iT;
            U(10);
            d0(iT2);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void q(int i, boolean z) {
            U(6);
            this.b--;
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void s(int i) {
            c0(i, 3);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void t(int i, int i2) {
            U(15);
            Y(i2);
            c0(i, 0);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void x(int i, ByteString byteString) {
            try {
                byteString.v(this);
                U(10);
                d0(byteString.size());
                throw null;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void z(int i, Object obj, Schema schema) {
            int iT = T();
            schema.g(obj, this);
            int iT2 = T() - iT;
            U(10);
            d0(iT2);
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SafeHeapWriter extends BinaryWriter {
        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void F(int i) {
            c0(i, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void N(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void P(int i, Object obj, Schema schema) {
            c0(i, 4);
            schema.g(obj, this);
            c0(i, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void Q(ByteBuffer byteBuffer) {
            byteBuffer.remaining();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void R(byte[] bArr, int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final int T() {
            return (0 - 0) + this.a;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void U(int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void V(boolean z) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void W(int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void X(long j) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void Y(int i) {
            if (i >= 0) {
                d0(i);
            } else {
                e0(i);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void a0(int i) {
            d0(CodedOutputStream.a0(i));
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void b(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void b0(long j) {
            e0(CodedOutputStream.b0(j));
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void c0(int i, int i2) {
            d0((i << 3) | i2);
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void d(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void d0(int i) {
            if ((i & (-128)) == 0) {
                throw null;
            }
            if ((i & (-16384)) == 0) {
                throw null;
            }
            if (((-2097152) & i) != 0) {
                throw null;
            }
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void e(long j, int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void e0(long j) {
            switch (BinaryWriter.S(j)) {
                case 1:
                    throw null;
                case 2:
                    throw null;
                case 3:
                    throw null;
                case 4:
                    throw null;
                case 5:
                    throw null;
                case 6:
                    throw null;
                case 7:
                    throw null;
                case 8:
                    throw null;
                case 9:
                    throw null;
                case 10:
                    throw null;
                default:
                    return;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void h(long j, int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void m(int i, String str) {
            str.length();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void n(long j, int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void o(int i, Object obj) {
            Protobuf protobuf = Protobuf.c;
            protobuf.getClass();
            protobuf.a(obj.getClass()).g(obj, this);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void q(int i, boolean z) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void s(int i) {
            c0(i, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void t(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void x(int i, ByteString byteString) {
            try {
                byteString.v(this);
                throw null;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void z(int i, Object obj, Schema schema) {
            schema.g(obj, this);
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class UnsafeDirectWriter extends BinaryWriter {
        public long b;

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void F(int i) {
            c0(i, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void N(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void P(int i, Object obj, Schema schema) {
            c0(i, 4);
            schema.g(obj, this);
            c0(i, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void Q(ByteBuffer byteBuffer) {
            byteBuffer.remaining();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void R(byte[] bArr, int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final int T() {
            return this.a + ((int) (0 - this.b));
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void U(int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void V(boolean z) {
            byte b = z ? (byte) 1 : (byte) 0;
            long j = this.b;
            this.b = j - 1;
            UnsafeUtil.l(j, b);
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void W(int i) {
            long j = this.b;
            this.b = j - 1;
            UnsafeUtil.l(j, (byte) ((i >> 24) & 255));
            long j2 = this.b;
            this.b = j2 - 1;
            UnsafeUtil.l(j2, (byte) ((i >> 16) & 255));
            long j3 = this.b;
            this.b = j3 - 1;
            UnsafeUtil.l(j3, (byte) ((i >> 8) & 255));
            long j4 = this.b;
            this.b = j4 - 1;
            UnsafeUtil.l(j4, (byte) (i & 255));
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void X(long j) {
            long j2 = this.b;
            this.b = j2 - 1;
            UnsafeUtil.l(j2, (byte) (((int) (j >> 56)) & 255));
            long j3 = this.b;
            this.b = j3 - 1;
            UnsafeUtil.l(j3, (byte) (((int) (j >> 48)) & 255));
            long j4 = this.b;
            this.b = j4 - 1;
            UnsafeUtil.l(j4, (byte) (((int) (j >> 40)) & 255));
            long j5 = this.b;
            this.b = j5 - 1;
            UnsafeUtil.l(j5, (byte) (((int) (j >> 32)) & 255));
            long j6 = this.b;
            this.b = j6 - 1;
            UnsafeUtil.l(j6, (byte) (((int) (j >> 24)) & 255));
            long j7 = this.b;
            this.b = j7 - 1;
            UnsafeUtil.l(j7, (byte) (((int) (j >> 16)) & 255));
            long j8 = this.b;
            this.b = j8 - 1;
            UnsafeUtil.l(j8, (byte) (((int) (j >> 8)) & 255));
            long j9 = this.b;
            this.b = j9 - 1;
            UnsafeUtil.l(j9, (byte) (((int) j) & 255));
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void Y(int i) {
            if (i >= 0) {
                d0(i);
            } else {
                e0(i);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void a0(int i) {
            d0(CodedOutputStream.a0(i));
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void b(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void b0(long j) {
            e0(CodedOutputStream.b0(j));
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void c0(int i, int i2) {
            d0((i << 3) | i2);
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void d(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void d0(int i) {
            if ((i & (-128)) == 0) {
                long j = this.b;
                this.b = j - 1;
                UnsafeUtil.l(j, (byte) i);
                return;
            }
            if ((i & (-16384)) == 0) {
                long j2 = this.b;
                this.b = j2 - 1;
                UnsafeUtil.l(j2, (byte) (i >>> 7));
                long j3 = this.b;
                this.b = j3 - 1;
                UnsafeUtil.l(j3, (byte) ((i & 127) | 128));
                return;
            }
            int i2 = (-2097152) & i;
            long j4 = this.b;
            if (i2 == 0) {
                this.b = j4 - 1;
                UnsafeUtil.l(j4, (byte) (i >>> 14));
                long j5 = this.b;
                this.b = j5 - 1;
                UnsafeUtil.l(j5, (byte) (((i >>> 7) & 127) | 128));
                long j6 = this.b;
                this.b = j6 - 1;
                UnsafeUtil.l(j6, (byte) ((i & 127) | 128));
                return;
            }
            if (((-268435456) & i) == 0) {
                this.b = j4 - 1;
                UnsafeUtil.l(j4, (byte) (i >>> 21));
                long j7 = this.b;
                this.b = j7 - 1;
                UnsafeUtil.l(j7, (byte) (((i >>> 14) & 127) | 128));
                long j8 = this.b;
                this.b = j8 - 1;
                UnsafeUtil.l(j8, (byte) (((i >>> 7) & 127) | 128));
                long j9 = this.b;
                this.b = j9 - 1;
                UnsafeUtil.l(j9, (byte) ((i & 127) | 128));
                return;
            }
            this.b = j4 - 1;
            UnsafeUtil.l(j4, (byte) (i >>> 28));
            long j10 = this.b;
            this.b = j10 - 1;
            UnsafeUtil.l(j10, (byte) (((i >>> 21) & 127) | 128));
            long j11 = this.b;
            this.b = j11 - 1;
            UnsafeUtil.l(j11, (byte) (((i >>> 14) & 127) | 128));
            long j12 = this.b;
            this.b = j12 - 1;
            UnsafeUtil.l(j12, (byte) (((i >>> 7) & 127) | 128));
            long j13 = this.b;
            this.b = j13 - 1;
            UnsafeUtil.l(j13, (byte) ((i & 127) | 128));
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void e(long j, int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void e0(long j) {
            switch (BinaryWriter.S(j)) {
                case 1:
                    long j2 = this.b;
                    this.b = j2 - 1;
                    UnsafeUtil.l(j2, (byte) j);
                    break;
                case 2:
                    long j3 = this.b;
                    this.b = j3 - 1;
                    UnsafeUtil.l(j3, (byte) (j >>> 7));
                    long j4 = this.b;
                    this.b = j4 - 1;
                    UnsafeUtil.l(j4, (byte) ((((int) j) & 127) | 128));
                    break;
                case 3:
                    long j5 = this.b;
                    this.b = j5 - 1;
                    UnsafeUtil.l(j5, (byte) (((int) j) >>> 14));
                    long j6 = this.b;
                    this.b = j6 - 1;
                    UnsafeUtil.l(j6, (byte) (((j >>> 7) & 127) | 128));
                    long j7 = this.b;
                    this.b = j7 - 1;
                    UnsafeUtil.l(j7, (byte) ((j & 127) | 128));
                    break;
                case 4:
                    long j8 = this.b;
                    this.b = j8 - 1;
                    UnsafeUtil.l(j8, (byte) (j >>> 21));
                    long j9 = this.b;
                    this.b = j9 - 1;
                    UnsafeUtil.l(j9, (byte) (((j >>> 14) & 127) | 128));
                    long j10 = this.b;
                    this.b = j10 - 1;
                    UnsafeUtil.l(j10, (byte) (((j >>> 7) & 127) | 128));
                    long j11 = this.b;
                    this.b = j11 - 1;
                    UnsafeUtil.l(j11, (byte) ((j & 127) | 128));
                    break;
                case 5:
                    long j12 = this.b;
                    this.b = j12 - 1;
                    UnsafeUtil.l(j12, (byte) (j >>> 28));
                    long j13 = this.b;
                    this.b = j13 - 1;
                    UnsafeUtil.l(j13, (byte) (((j >>> 21) & 127) | 128));
                    long j14 = this.b;
                    this.b = j14 - 1;
                    UnsafeUtil.l(j14, (byte) (((j >>> 14) & 127) | 128));
                    long j15 = this.b;
                    this.b = j15 - 1;
                    UnsafeUtil.l(j15, (byte) (((j >>> 7) & 127) | 128));
                    long j16 = this.b;
                    this.b = j16 - 1;
                    UnsafeUtil.l(j16, (byte) ((j & 127) | 128));
                    break;
                case 6:
                    long j17 = this.b;
                    this.b = j17 - 1;
                    UnsafeUtil.l(j17, (byte) (j >>> 35));
                    long j18 = this.b;
                    this.b = j18 - 1;
                    UnsafeUtil.l(j18, (byte) (((j >>> 28) & 127) | 128));
                    long j19 = this.b;
                    this.b = j19 - 1;
                    UnsafeUtil.l(j19, (byte) (((j >>> 21) & 127) | 128));
                    long j20 = this.b;
                    this.b = j20 - 1;
                    UnsafeUtil.l(j20, (byte) (((j >>> 14) & 127) | 128));
                    long j21 = this.b;
                    this.b = j21 - 1;
                    UnsafeUtil.l(j21, (byte) (((j >>> 7) & 127) | 128));
                    long j22 = this.b;
                    this.b = j22 - 1;
                    UnsafeUtil.l(j22, (byte) ((j & 127) | 128));
                    break;
                case 7:
                    long j23 = this.b;
                    this.b = j23 - 1;
                    UnsafeUtil.l(j23, (byte) (j >>> 42));
                    long j24 = this.b;
                    this.b = j24 - 1;
                    UnsafeUtil.l(j24, (byte) (((j >>> 35) & 127) | 128));
                    long j25 = this.b;
                    this.b = j25 - 1;
                    UnsafeUtil.l(j25, (byte) (((j >>> 28) & 127) | 128));
                    long j26 = this.b;
                    this.b = j26 - 1;
                    UnsafeUtil.l(j26, (byte) (((j >>> 21) & 127) | 128));
                    long j27 = this.b;
                    this.b = j27 - 1;
                    UnsafeUtil.l(j27, (byte) (((j >>> 14) & 127) | 128));
                    long j28 = this.b;
                    this.b = j28 - 1;
                    UnsafeUtil.l(j28, (byte) (((j >>> 7) & 127) | 128));
                    long j29 = this.b;
                    this.b = j29 - 1;
                    UnsafeUtil.l(j29, (byte) ((j & 127) | 128));
                    break;
                case 8:
                    long j30 = this.b;
                    this.b = j30 - 1;
                    UnsafeUtil.l(j30, (byte) (j >>> 49));
                    long j31 = this.b;
                    this.b = j31 - 1;
                    UnsafeUtil.l(j31, (byte) (((j >>> 42) & 127) | 128));
                    long j32 = this.b;
                    this.b = j32 - 1;
                    UnsafeUtil.l(j32, (byte) (((j >>> 35) & 127) | 128));
                    long j33 = this.b;
                    this.b = j33 - 1;
                    UnsafeUtil.l(j33, (byte) (((j >>> 28) & 127) | 128));
                    long j34 = this.b;
                    this.b = j34 - 1;
                    UnsafeUtil.l(j34, (byte) (((j >>> 21) & 127) | 128));
                    long j35 = this.b;
                    this.b = j35 - 1;
                    UnsafeUtil.l(j35, (byte) (((j >>> 14) & 127) | 128));
                    long j36 = this.b;
                    this.b = j36 - 1;
                    UnsafeUtil.l(j36, (byte) (((j >>> 7) & 127) | 128));
                    long j37 = this.b;
                    this.b = j37 - 1;
                    UnsafeUtil.l(j37, (byte) ((j & 127) | 128));
                    break;
                case 9:
                    long j38 = this.b;
                    this.b = j38 - 1;
                    UnsafeUtil.l(j38, (byte) (j >>> 56));
                    long j39 = this.b;
                    this.b = j39 - 1;
                    UnsafeUtil.l(j39, (byte) (((j >>> 49) & 127) | 128));
                    long j40 = this.b;
                    this.b = j40 - 1;
                    UnsafeUtil.l(j40, (byte) (((j >>> 42) & 127) | 128));
                    long j41 = this.b;
                    this.b = j41 - 1;
                    UnsafeUtil.l(j41, (byte) (((j >>> 35) & 127) | 128));
                    long j42 = this.b;
                    this.b = j42 - 1;
                    UnsafeUtil.l(j42, (byte) (((j >>> 28) & 127) | 128));
                    long j43 = this.b;
                    this.b = j43 - 1;
                    UnsafeUtil.l(j43, (byte) (((j >>> 21) & 127) | 128));
                    long j44 = this.b;
                    this.b = j44 - 1;
                    UnsafeUtil.l(j44, (byte) (((j >>> 14) & 127) | 128));
                    long j45 = this.b;
                    this.b = j45 - 1;
                    UnsafeUtil.l(j45, (byte) (((j >>> 7) & 127) | 128));
                    long j46 = this.b;
                    this.b = j46 - 1;
                    UnsafeUtil.l(j46, (byte) ((j & 127) | 128));
                    break;
                case 10:
                    long j47 = this.b;
                    this.b = j47 - 1;
                    UnsafeUtil.l(j47, (byte) (j >>> 63));
                    long j48 = this.b;
                    this.b = j48 - 1;
                    UnsafeUtil.l(j48, (byte) (((j >>> 56) & 127) | 128));
                    long j49 = this.b;
                    this.b = j49 - 1;
                    UnsafeUtil.l(j49, (byte) (((j >>> 49) & 127) | 128));
                    long j50 = this.b;
                    this.b = j50 - 1;
                    UnsafeUtil.l(j50, (byte) (((j >>> 42) & 127) | 128));
                    long j51 = this.b;
                    this.b = j51 - 1;
                    UnsafeUtil.l(j51, (byte) (((j >>> 35) & 127) | 128));
                    long j52 = this.b;
                    this.b = j52 - 1;
                    UnsafeUtil.l(j52, (byte) (((j >>> 28) & 127) | 128));
                    long j53 = this.b;
                    this.b = j53 - 1;
                    UnsafeUtil.l(j53, (byte) (((j >>> 21) & 127) | 128));
                    long j54 = this.b;
                    this.b = j54 - 1;
                    UnsafeUtil.l(j54, (byte) (((j >>> 14) & 127) | 128));
                    long j55 = this.b;
                    this.b = j55 - 1;
                    UnsafeUtil.l(j55, (byte) (((j >>> 7) & 127) | 128));
                    long j56 = this.b;
                    this.b = j56 - 1;
                    UnsafeUtil.l(j56, (byte) ((j & 127) | 128));
                    break;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void h(long j, int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void m(int i, String str) {
            str.length();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void n(long j, int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void o(int i, Object obj) {
            Protobuf protobuf = Protobuf.c;
            protobuf.getClass();
            protobuf.a(obj.getClass()).g(obj, this);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void q(int i, boolean z) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void s(int i) {
            c0(i, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void t(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void x(int i, ByteString byteString) {
            try {
                byteString.v(this);
                throw null;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void z(int i, Object obj, Schema schema) {
            schema.g(obj, this);
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class UnsafeHeapWriter extends BinaryWriter {
        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void F(int i) {
            c0(i, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void N(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void P(int i, Object obj, Schema schema) {
            c0(i, 4);
            schema.g(obj, this);
            c0(i, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void Q(ByteBuffer byteBuffer) {
            byteBuffer.remaining();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteOutput
        public final void R(byte[] bArr, int i, int i2) {
            if (i >= 0 && i + i2 <= bArr.length) {
                throw null;
            }
            throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final int T() {
            return this.a + ((int) (0 - 0));
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void U(int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void V(boolean z) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void W(int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void X(long j) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void Y(int i) {
            if (i >= 0) {
                d0(i);
            } else {
                e0(i);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void a0(int i) {
            d0(CodedOutputStream.a0(i));
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void b(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void b0(long j) {
            e0(CodedOutputStream.b0(j));
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void c0(int i, int i2) {
            d0((i << 3) | i2);
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void d(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void d0(int i) {
            if ((i & (-128)) == 0) {
                throw null;
            }
            if ((i & (-16384)) == 0) {
                throw null;
            }
            if (((-2097152) & i) != 0) {
                throw null;
            }
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void e(long j, int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.BinaryWriter
        public final void e0(long j) {
            switch (BinaryWriter.S(j)) {
                case 1:
                    throw null;
                case 2:
                    throw null;
                case 3:
                    throw null;
                case 4:
                    throw null;
                case 5:
                    throw null;
                case 6:
                    throw null;
                case 7:
                    throw null;
                case 8:
                    throw null;
                case 9:
                    throw null;
                case 10:
                    throw null;
                default:
                    return;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void h(long j, int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void m(int i, String str) {
            str.length();
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void n(long j, int i) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void o(int i, Object obj) {
            Protobuf protobuf = Protobuf.c;
            protobuf.getClass();
            protobuf.a(obj.getClass()).g(obj, this);
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void q(int i, boolean z) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void s(int i) {
            c0(i, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void t(int i, int i2) {
            throw null;
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void x(int i, ByteString byteString) {
            try {
                byteString.v(this);
                throw null;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.Writer
        public final void z(int i, Object obj, Schema schema) {
            schema.g(obj, this);
            throw null;
        }
    }

    public static byte S(long j) {
        byte b;
        if (((-128) & j) == 0) {
            return (byte) 1;
        }
        if (j < 0) {
            return (byte) 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            b = 6;
        } else {
            b = 2;
        }
        if (((-2097152) & j) != 0) {
            b = (byte) (b + 2);
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? (byte) (b + 1) : b;
    }

    public static final void Z(BinaryWriter binaryWriter, int i, WireFormat.FieldType fieldType, Object obj) {
        switch (fieldType.ordinal()) {
            case 0:
                binaryWriter.u(((Double) obj).doubleValue(), i);
                break;
            case 1:
                binaryWriter.E(i, ((Float) obj).floatValue());
                break;
            case 2:
                binaryWriter.h(((Long) obj).longValue(), i);
                break;
            case 3:
                binaryWriter.h(((Long) obj).longValue(), i);
                break;
            case 4:
                binaryWriter.t(i, ((Integer) obj).intValue());
                break;
            case 5:
                binaryWriter.n(((Long) obj).longValue(), i);
                break;
            case 6:
                binaryWriter.d(i, ((Integer) obj).intValue());
                break;
            case 7:
                binaryWriter.q(i, ((Boolean) obj).booleanValue());
                break;
            case 8:
                binaryWriter.m(i, (String) obj);
                break;
            case 9:
            default:
                y5.p(fieldType, "Unsupported map value type for: ");
                break;
            case 10:
                binaryWriter.o(i, obj);
                break;
            case 11:
                binaryWriter.x(i, (ByteString) obj);
                break;
            case 12:
                binaryWriter.b(i, ((Integer) obj).intValue());
                break;
            case 13:
                if (obj instanceof Internal.EnumLite) {
                    binaryWriter.t(i, ((Internal.EnumLite) obj).g());
                } else if (!(obj instanceof Integer)) {
                    j.x("Unexpected type for enum in map.");
                } else {
                    binaryWriter.t(i, ((Integer) obj).intValue());
                }
                break;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                binaryWriter.d(i, ((Integer) obj).intValue());
                break;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                binaryWriter.n(((Long) obj).longValue(), i);
                break;
            case 16:
                binaryWriter.N(i, ((Integer) obj).intValue());
                break;
            case 17:
                binaryWriter.e(((Long) obj).longValue(), i);
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void A(int i, List list, boolean z) {
        if (!(list instanceof BooleanArrayList)) {
            if (!z) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    q(i, ((Boolean) list.get(size)).booleanValue());
                }
                return;
            }
            U(list.size() + 10);
            int iT = T();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                V(((Boolean) list.get(size2)).booleanValue());
            }
            d0(T() - iT);
            c0(i, 2);
            return;
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) list;
        int i2 = booleanArrayList.h;
        if (!z) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                q(i, booleanArrayList.g(i3));
            }
            return;
        }
        U(i2 + 10);
        int iT2 = T();
        for (int i4 = booleanArrayList.h - 1; i4 >= 0; i4--) {
            V(booleanArrayList.g(i4));
        }
        d0(T() - iT2);
        c0(i, 2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void B(int i, List list, boolean z) {
        if (!(list instanceof IntArrayList)) {
            if (!z) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    b(i, ((Integer) list.get(size)).intValue());
                }
                return;
            }
            U((list.size() * 5) + 10);
            int iT = T();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                d0(((Integer) list.get(size2)).intValue());
            }
            d0(T() - iT);
            c0(i, 2);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int i2 = intArrayList.h;
        if (!z) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                b(i, intArrayList.g(i3));
            }
            return;
        }
        U((i2 * 5) + 10);
        int iT2 = T();
        for (int i4 = intArrayList.h - 1; i4 >= 0; i4--) {
            d0(intArrayList.g(i4));
        }
        d0(T() - iT2);
        c0(i, 2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void C(int i, List list, boolean z) {
        if (!(list instanceof LongArrayList)) {
            if (!z) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    e(((Long) list.get(size)).longValue(), i);
                }
                return;
            }
            U((list.size() * 10) + 10);
            int iT = T();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                b0(((Long) list.get(size2)).longValue());
            }
            d0(T() - iT);
            c0(i, 2);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int i2 = longArrayList.h;
        if (!z) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                e(longArrayList.g(i3), i);
            }
            return;
        }
        U((i2 * 10) + 10);
        int iT2 = T();
        for (int i4 = longArrayList.h - 1; i4 >= 0; i4--) {
            b0(longArrayList.g(i4));
        }
        d0(T() - iT2);
        c0(i, 2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void D(long j, int i) {
        n(j, i);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void E(int i, float f) {
        d(i, Float.floatToRawIntBits(f));
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void G(int i, List list, boolean z) {
        if (!(list instanceof IntArrayList)) {
            if (!z) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    N(i, ((Integer) list.get(size)).intValue());
                }
                return;
            }
            U((list.size() * 5) + 10);
            int iT = T();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                a0(((Integer) list.get(size2)).intValue());
            }
            d0(T() - iT);
            c0(i, 2);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int i2 = intArrayList.h;
        if (!z) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                N(i, intArrayList.g(i3));
            }
            return;
        }
        U((i2 * 5) + 10);
        int iT2 = T();
        for (int i4 = intArrayList.h - 1; i4 >= 0; i4--) {
            a0(intArrayList.g(i4));
        }
        d0(T() - iT2);
        c0(i, 2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void H(int i, int i2) {
        t(i, i2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void I(int i, List list, boolean z) {
        g(i, list, z);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void J(long j, int i) {
        h(j, i);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void K(int i, List list, boolean z) {
        p(i, list, z);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void L(int i, List list, boolean z) {
        if (!(list instanceof DoubleArrayList)) {
            if (!z) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    u(((Double) list.get(size)).doubleValue(), i);
                }
                return;
            }
            U((list.size() * 8) + 10);
            int iT = T();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                X(Double.doubleToRawLongBits(((Double) list.get(size2)).doubleValue()));
            }
            d0(T() - iT);
            c0(i, 2);
            return;
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) list;
        int i2 = doubleArrayList.h;
        if (!z) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                u(doubleArrayList.g(i3), i);
            }
            return;
        }
        U((i2 * 8) + 10);
        int iT2 = T();
        for (int i4 = doubleArrayList.h - 1; i4 >= 0; i4--) {
            X(Double.doubleToRawLongBits(doubleArrayList.g(i4)));
        }
        d0(T() - iT2);
        c0(i, 2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void M(int i, MapEntryLite.Metadata metadata, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            int iT = T();
            Z(this, 2, metadata.b, entry.getValue());
            Z(this, 1, metadata.a, entry.getKey());
            d0(T() - iT);
            c0(i, 2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void O(int i, List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            x(i, (ByteString) list.get(size));
        }
    }

    public abstract int T();

    public abstract void U(int i);

    public abstract void V(boolean z);

    public abstract void W(int i);

    public abstract void X(long j);

    public abstract void Y(int i);

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void a(int i, List list, boolean z) {
        if (!(list instanceof FloatArrayList)) {
            if (!z) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    E(i, ((Float) list.get(size)).floatValue());
                }
                return;
            }
            U((list.size() * 4) + 10);
            int iT = T();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                W(Float.floatToRawIntBits(((Float) list.get(size2)).floatValue()));
            }
            d0(T() - iT);
            c0(i, 2);
            return;
        }
        FloatArrayList floatArrayList = (FloatArrayList) list;
        int i2 = floatArrayList.h;
        if (!z) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                E(i, floatArrayList.g(i3));
            }
            return;
        }
        U((i2 * 4) + 10);
        int iT2 = T();
        for (int i4 = floatArrayList.h - 1; i4 >= 0; i4--) {
            W(Float.floatToRawIntBits(floatArrayList.g(i4)));
        }
        d0(T() - iT2);
        c0(i, 2);
    }

    public abstract void a0(int i);

    public abstract void b0(long j);

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void c(int i, Object obj) {
        c0(1, 4);
        if (obj instanceof ByteString) {
            x(3, (ByteString) obj);
        } else {
            o(3, obj);
        }
        b(2, i);
        c0(1, 3);
    }

    public abstract void c0(int i, int i2);

    public abstract void d0(int i);

    public abstract void e0(long j);

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void f(int i, List list, boolean z) {
        v(i, list, z);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void g(int i, List list, boolean z) {
        if (!(list instanceof LongArrayList)) {
            if (!z) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    h(((Long) list.get(size)).longValue(), i);
                }
                return;
            }
            U((list.size() * 10) + 10);
            int iT = T();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                e0(((Long) list.get(size2)).longValue());
            }
            d0(T() - iT);
            c0(i, 2);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int i2 = longArrayList.h;
        if (!z) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                h(longArrayList.g(i3), i);
            }
            return;
        }
        U((i2 * 10) + 10);
        int iT2 = T();
        for (int i4 = longArrayList.h - 1; i4 >= 0; i4--) {
            e0(longArrayList.g(i4));
        }
        d0(T() - iT2);
        c0(i, 2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final Writer.FieldOrder i() {
        return Writer.FieldOrder.g;
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void j(int i, List list, Schema schema) {
        for (int size = list.size() - 1; size >= 0; size--) {
            z(i, list.get(size), schema);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void k(int i, List list) {
        if (!(list instanceof LazyStringList)) {
            for (int size = list.size() - 1; size >= 0; size--) {
                m(i, (String) list.get(size));
            }
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Object objA1 = lazyStringList.A1(size2);
            if (objA1 instanceof String) {
                m(i, (String) objA1);
            } else {
                x(i, (ByteString) objA1);
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void l(int i, List list, Schema schema) {
        for (int size = list.size() - 1; size >= 0; size--) {
            P(i, list.get(size), schema);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void p(int i, List list, boolean z) {
        if (!(list instanceof IntArrayList)) {
            if (!z) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    t(i, ((Integer) list.get(size)).intValue());
                }
                return;
            }
            U((list.size() * 10) + 10);
            int iT = T();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                Y(((Integer) list.get(size2)).intValue());
            }
            d0(T() - iT);
            c0(i, 2);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int i2 = intArrayList.h;
        if (!z) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                t(i, intArrayList.g(i3));
            }
            return;
        }
        U((i2 * 10) + 10);
        int iT2 = T();
        for (int i4 = intArrayList.h - 1; i4 >= 0; i4--) {
            Y(intArrayList.g(i4));
        }
        d0(T() - iT2);
        c0(i, 2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void r(int i, int i2) {
        d(i, i2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void u(double d, int i) {
        n(Double.doubleToRawLongBits(d), i);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void v(int i, List list, boolean z) {
        if (!(list instanceof LongArrayList)) {
            if (!z) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    n(((Long) list.get(size)).longValue(), i);
                }
                return;
            }
            U((list.size() * 8) + 10);
            int iT = T();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                X(((Long) list.get(size2)).longValue());
            }
            d0(T() - iT);
            c0(i, 2);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int i2 = longArrayList.h;
        if (!z) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                n(longArrayList.g(i3), i);
            }
            return;
        }
        U((i2 * 8) + 10);
        int iT2 = T();
        for (int i4 = longArrayList.h - 1; i4 >= 0; i4--) {
            X(longArrayList.g(i4));
        }
        d0(T() - iT2);
        c0(i, 2);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void w(int i, List list, boolean z) {
        y(i, list, z);
    }

    @Override // androidx.datastore.preferences.protobuf.Writer
    public final void y(int i, List list, boolean z) {
        if (!(list instanceof IntArrayList)) {
            if (!z) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    d(i, ((Integer) list.get(size)).intValue());
                }
                return;
            }
            U((list.size() * 4) + 10);
            int iT = T();
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                W(((Integer) list.get(size2)).intValue());
            }
            d0(T() - iT);
            c0(i, 2);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int i2 = intArrayList.h;
        if (!z) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                d(i, intArrayList.g(i3));
            }
            return;
        }
        U((i2 * 4) + 10);
        int iT2 = T();
        for (int i4 = intArrayList.h - 1; i4 >= 0; i4--) {
            W(intArrayList.g(i4));
        }
        d0(T() - iT2);
        c0(i, 2);
    }
}
