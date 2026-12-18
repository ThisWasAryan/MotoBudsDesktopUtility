package androidx.datastore.preferences.protobuf;

import defpackage.e3;
import defpackage.j;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class CodedInputStream {
    public int a;
    public CodedInputStreamReader b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ArrayDecoder extends CodedInputStream {
        public final byte[] c;
        public int d;
        public int e;
        public int f;
        public final int g;
        public int h;
        public int i = Integer.MAX_VALUE;

        public ArrayDecoder(byte[] bArr, int i, int i2, boolean z) {
            this.c = bArr;
            this.d = i2 + i;
            this.f = i;
            this.g = i;
        }

        public final int B() throws InvalidProtocolBufferException {
            int i = this.f;
            if (this.d - i < 4) {
                throw InvalidProtocolBufferException.g();
            }
            this.f = i + 4;
            byte[] bArr = this.c;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        public final long C() throws InvalidProtocolBufferException {
            int i = this.f;
            if (this.d - i < 8) {
                throw InvalidProtocolBufferException.g();
            }
            this.f = i + 8;
            byte[] bArr = this.c;
            return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
        }

        public final int D() {
            int i;
            int i2 = this.f;
            int i3 = this.d;
            if (i3 != i2) {
                int i4 = i2 + 1;
                byte[] bArr = this.c;
                byte b = bArr[i2];
                if (b >= 0) {
                    this.f = i4;
                    return b;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << 14) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << 21);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b2 = bArr[i9];
                                int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                                if (b2 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    int i12 = i2 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i12;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.f = i5;
                    return i;
                }
            }
            return (int) F();
        }

        public final long E() {
            long j;
            long j2;
            long j3;
            long j4;
            int i = this.f;
            int i2 = this.d;
            if (i2 != i) {
                int i3 = i + 1;
                byte[] bArr = this.c;
                byte b = bArr[i];
                if (b >= 0) {
                    this.f = i3;
                    return b;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << 14) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << 21);
                            if (i9 < 0) {
                                j4 = (-2080896) ^ i9;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (((long) bArr[i8]) << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    i8 = i + 6;
                                    long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (((long) bArr[i8]) << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i8 = i + 8;
                                            j7 = j6 ^ (((long) bArr[i4]) << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (((long) bArr[i8]) << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    int i10 = i + 10;
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i10;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j4 = j2 ^ j7;
                                }
                                j = j3 ^ j6;
                            }
                            i4 = i8;
                            j = j4;
                        }
                    }
                    this.f = i4;
                    return j;
                }
            }
            return F();
        }

        public final long F() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                int i2 = this.f;
                if (i2 == this.d) {
                    throw InvalidProtocolBufferException.g();
                }
                this.f = i2 + 1;
                byte b = this.c[i2];
                j |= ((long) (b & 127)) << i;
                if ((b & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.d();
        }

        public final void G() {
            int i = this.d + this.e;
            this.d = i;
            int i2 = i - this.g;
            int i3 = this.i;
            if (i2 <= i3) {
                this.e = 0;
                return;
            }
            int i4 = i2 - i3;
            this.e = i4;
            this.d = i - i4;
        }

        public final void H(int i) throws InvalidProtocolBufferException {
            if (i >= 0) {
                int i2 = this.d;
                int i3 = this.f;
                if (i <= i2 - i3) {
                    this.f = i3 + i;
                    return;
                }
            }
            if (i >= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.e();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final void a(int i) throws InvalidProtocolBufferException {
            if (this.h != i) {
                throw InvalidProtocolBufferException.a();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int b() {
            return this.f - this.g;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean c() {
            return this.f == this.d;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final void f(int i) {
            this.i = i;
            G();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int g(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.e();
            }
            int iB = i + b();
            if (iB < 0) {
                throw InvalidProtocolBufferException.f();
            }
            int i2 = this.i;
            if (iB > i2) {
                throw InvalidProtocolBufferException.g();
            }
            this.i = iB;
            G();
            return i2;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean h() {
            return E() != 0;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0042  */
        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final ByteString i() throws InvalidProtocolBufferException {
            byte[] bArrCopyOfRange;
            int iD = D();
            byte[] bArr = this.c;
            if (iD > 0) {
                int i = this.d;
                int i2 = this.f;
                if (iD <= i - i2) {
                    ByteString byteStringH = ByteString.h(bArr, i2, iD);
                    this.f += iD;
                    return byteStringH;
                }
            }
            if (iD == 0) {
                return ByteString.g;
            }
            if (iD > 0) {
                int i3 = this.d;
                int i4 = this.f;
                if (iD <= i3 - i4) {
                    int i5 = iD + i4;
                    this.f = i5;
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
                } else {
                    if (iD <= 0) {
                        throw InvalidProtocolBufferException.g();
                    }
                    if (iD == 0) {
                        throw InvalidProtocolBufferException.e();
                    }
                    bArrCopyOfRange = Internal.b;
                }
            } else {
                if (iD <= 0) {
                    throw InvalidProtocolBufferException.g();
                }
                if (iD == 0) {
                    throw InvalidProtocolBufferException.e();
                }
                bArrCopyOfRange = Internal.b;
            }
            ByteString byteString = ByteString.g;
            return new ByteString.LiteralByteString(bArrCopyOfRange);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final double j() {
            return Double.longBitsToDouble(C());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int k() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int l() {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long m() {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final float n() {
            return Float.intBitsToFloat(B());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int o() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long p() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int q() {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long r() {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int s() {
            int iD = D();
            return (-(iD & 1)) ^ (iD >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long t() {
            long jE = E();
            return (-(jE & 1)) ^ (jE >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final String u() throws InvalidProtocolBufferException {
            int iD = D();
            if (iD > 0) {
                int i = this.d;
                int i2 = this.f;
                if (iD <= i - i2) {
                    String str = new String(this.c, i2, iD, Internal.a);
                    this.f += iD;
                    return str;
                }
            }
            if (iD == 0) {
                return "";
            }
            if (iD < 0) {
                throw InvalidProtocolBufferException.e();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final String v() throws InvalidProtocolBufferException {
            int iD = D();
            if (iD > 0) {
                int i = this.d;
                int i2 = this.f;
                if (iD <= i - i2) {
                    String strA = Utf8.a.a(this.c, i2, iD);
                    this.f += iD;
                    return strA;
                }
            }
            if (iD == 0) {
                return "";
            }
            if (iD <= 0) {
                throw InvalidProtocolBufferException.e();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int w() throws InvalidProtocolBufferException {
            if (c()) {
                this.h = 0;
                return 0;
            }
            int iD = D();
            this.h = iD;
            if ((iD >>> 3) != 0) {
                return iD;
            }
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int x() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long y() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean z(int i) throws InvalidProtocolBufferException {
            int i2 = i & 7;
            int i3 = 0;
            if (i2 != 0) {
                if (i2 == 1) {
                    H(8);
                    return true;
                }
                if (i2 == 2) {
                    H(D());
                    return true;
                }
                if (i2 == 3) {
                    A();
                    a(((i >>> 3) << 3) | 4);
                    return true;
                }
                if (i2 == 4) {
                    return false;
                }
                if (i2 != 5) {
                    throw InvalidProtocolBufferException.c();
                }
                H(4);
                return true;
            }
            int i4 = this.d - this.f;
            byte[] bArr = this.c;
            if (i4 >= 10) {
                while (i3 < 10) {
                    int i5 = this.f;
                    this.f = i5 + 1;
                    if (bArr[i5] < 0) {
                        i3++;
                    }
                }
                throw InvalidProtocolBufferException.d();
            }
            while (i3 < 10) {
                int i6 = this.f;
                if (i6 == this.d) {
                    throw InvalidProtocolBufferException.g();
                }
                this.f = i6 + 1;
                if (bArr[i6] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.d();
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class IterableDirectByteBufferDecoder extends CodedInputStream {
        public final Iterator c;
        public ByteBuffer d;
        public int e;
        public int f;
        public int h;
        public long j;
        public long k;
        public long l;
        public int g = Integer.MAX_VALUE;
        public int i = 0;

        public IterableDirectByteBufferDecoder(ArrayList arrayList, int i) {
            this.e = i;
            this.c = arrayList.iterator();
            if (i != 0) {
                L();
                return;
            }
            this.d = Internal.c;
            this.j = 0L;
            this.k = 0L;
            this.l = 0L;
        }

        public final long B() {
            return this.l - this.j;
        }

        public final byte C() throws InvalidProtocolBufferException {
            if (B() == 0) {
                if (!this.c.hasNext()) {
                    throw InvalidProtocolBufferException.g();
                }
                L();
            }
            long j = this.j;
            this.j = 1 + j;
            return UnsafeUtil.c.f(j);
        }

        public final void D(int i, byte[] bArr) throws InvalidProtocolBufferException {
            if (i < 0 || i > J()) {
                if (i > 0) {
                    throw InvalidProtocolBufferException.g();
                }
                if (i != 0) {
                    throw InvalidProtocolBufferException.e();
                }
                return;
            }
            int i2 = i;
            while (i2 > 0) {
                if (B() == 0) {
                    if (!this.c.hasNext()) {
                        throw InvalidProtocolBufferException.g();
                    }
                    L();
                }
                int iMin = Math.min(i2, (int) B());
                long j = iMin;
                UnsafeUtil.c.c(this.j, bArr, i - i2, j);
                i2 -= iMin;
                this.j += j;
            }
        }

        public final int E() {
            if (B() < 4) {
                return ((C() & 255) << 24) | (C() & 255) | ((C() & 255) << 8) | ((C() & 255) << 16);
            }
            long j = this.j;
            this.j = 4 + j;
            UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.c;
            return ((memoryAccessor.f(j + 3) & 255) << 24) | (memoryAccessor.f(j) & 255) | ((memoryAccessor.f(1 + j) & 255) << 8) | ((memoryAccessor.f(2 + j) & 255) << 16);
        }

        public final long F() throws InvalidProtocolBufferException {
            char c;
            long jC;
            byte bC;
            if (B() >= 8) {
                long j = this.j;
                this.j = 8 + j;
                UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.c;
                c = '8';
                jC = (((long) memoryAccessor.f(j)) & 255) | ((((long) memoryAccessor.f(j + 1)) & 255) << 8) | ((((long) memoryAccessor.f(j + 2)) & 255) << 16) | ((((long) memoryAccessor.f(3 + j)) & 255) << 24) | ((((long) memoryAccessor.f(4 + j)) & 255) << 32) | ((((long) memoryAccessor.f(5 + j)) & 255) << 40) | ((((long) memoryAccessor.f(6 + j)) & 255) << 48);
                bC = memoryAccessor.f(j + 7);
            } else {
                c = '8';
                jC = (((long) C()) & 255) | ((((long) C()) & 255) << 8) | ((((long) C()) & 255) << 16) | ((((long) C()) & 255) << 24) | ((((long) C()) & 255) << 32) | ((((long) C()) & 255) << 40) | ((((long) C()) & 255) << 48);
                bC = C();
            }
            return jC | ((((long) bC) & 255) << c);
        }

        public final int G() {
            int i;
            long j = this.j;
            if (this.l != j) {
                long j2 = j + 1;
                UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.c;
                byte bF = memoryAccessor.f(j);
                if (bF >= 0) {
                    this.j++;
                    return bF;
                }
                if (this.l - this.j >= 10) {
                    long j3 = 2 + j;
                    int iF = (memoryAccessor.f(j2) << 7) ^ bF;
                    if (iF < 0) {
                        i = iF ^ (-128);
                    } else {
                        long j4 = 3 + j;
                        int iF2 = (memoryAccessor.f(j3) << 14) ^ iF;
                        if (iF2 >= 0) {
                            i = iF2 ^ 16256;
                        } else {
                            long j5 = 4 + j;
                            int iF3 = iF2 ^ (memoryAccessor.f(j4) << 21);
                            if (iF3 < 0) {
                                i = (-2080896) ^ iF3;
                            } else {
                                j4 = 5 + j;
                                byte bF2 = memoryAccessor.f(j5);
                                int i2 = (iF3 ^ (bF2 << 28)) ^ 266354560;
                                if (bF2 < 0) {
                                    j5 = 6 + j;
                                    if (memoryAccessor.f(j4) < 0) {
                                        j4 = 7 + j;
                                        if (memoryAccessor.f(j5) < 0) {
                                            j5 = 8 + j;
                                            if (memoryAccessor.f(j4) < 0) {
                                                j4 = 9 + j;
                                                if (memoryAccessor.f(j5) < 0) {
                                                    long j6 = j + 10;
                                                    if (memoryAccessor.f(j4) >= 0) {
                                                        i = i2;
                                                        j3 = j6;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i2;
                                }
                                i = i2;
                            }
                            j3 = j5;
                        }
                        j3 = j4;
                    }
                    this.j = j3;
                    return i;
                }
            }
            return (int) I();
        }

        public final long H() {
            long j;
            long j2;
            long j3;
            long j4 = this.j;
            if (this.l != j4) {
                long j5 = j4 + 1;
                UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.c;
                byte bF = memoryAccessor.f(j4);
                if (bF >= 0) {
                    this.j++;
                    return bF;
                }
                if (this.l - this.j >= 10) {
                    long j6 = 2 + j4;
                    int iF = (memoryAccessor.f(j5) << 7) ^ bF;
                    if (iF < 0) {
                        j = iF ^ (-128);
                    } else {
                        long j7 = 3 + j4;
                        int iF2 = (memoryAccessor.f(j6) << 14) ^ iF;
                        if (iF2 >= 0) {
                            j = iF2 ^ 16256;
                        } else {
                            long j8 = 4 + j4;
                            int iF3 = iF2 ^ (memoryAccessor.f(j7) << 21);
                            if (iF3 < 0) {
                                j = (-2080896) ^ iF3;
                                j6 = j8;
                            } else {
                                long j9 = 5 + j4;
                                long jF = (((long) memoryAccessor.f(j8)) << 28) ^ ((long) iF3);
                                if (jF >= 0) {
                                    j3 = 266354560;
                                } else {
                                    j7 = 6 + j4;
                                    long jF2 = jF ^ (((long) memoryAccessor.f(j9)) << 35);
                                    if (jF2 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        j9 = 7 + j4;
                                        jF = jF2 ^ (((long) memoryAccessor.f(j7)) << 42);
                                        if (jF >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            j7 = 8 + j4;
                                            jF2 = jF ^ (((long) memoryAccessor.f(j9)) << 49);
                                            if (jF2 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                j9 = 9 + j4;
                                                long jF3 = (jF2 ^ (((long) memoryAccessor.f(j7)) << 56)) ^ 71499008037633920L;
                                                if (jF3 < 0) {
                                                    long j10 = j4 + 10;
                                                    if (memoryAccessor.f(j9) >= 0) {
                                                        j6 = j10;
                                                        j = jF3;
                                                    }
                                                } else {
                                                    j = jF3;
                                                    j6 = j9;
                                                }
                                            }
                                        }
                                    }
                                    j = j2 ^ jF2;
                                }
                                j = j3 ^ jF;
                                j6 = j9;
                            }
                        }
                        j6 = j7;
                    }
                    this.j = j6;
                    return j;
                }
            }
            return I();
        }

        public final long I() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bC = C();
                j |= ((long) (bC & 127)) << i;
                if ((bC & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.d();
        }

        public final int J() {
            return (int) ((((long) (this.e - this.i)) - this.j) + this.k);
        }

        public final void K(int i) throws InvalidProtocolBufferException {
            if (i < 0 || i > (((long) (this.e - this.i)) - this.j) + this.k) {
                if (i >= 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.e();
            }
            while (i > 0) {
                if (B() == 0) {
                    if (!this.c.hasNext()) {
                        throw InvalidProtocolBufferException.g();
                    }
                    L();
                }
                int iMin = Math.min(i, (int) B());
                i -= iMin;
                this.j += (long) iMin;
            }
        }

        public final void L() {
            ByteBuffer byteBuffer = (ByteBuffer) this.c.next();
            this.d = byteBuffer;
            this.i += (int) (this.j - this.k);
            long jPosition = byteBuffer.position();
            this.j = jPosition;
            this.k = jPosition;
            this.l = this.d.limit();
            long jB = UnsafeUtil.b(this.d);
            this.j += jB;
            this.k += jB;
            this.l += jB;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final void a(int i) throws InvalidProtocolBufferException {
            if (this.h != i) {
                throw InvalidProtocolBufferException.a();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int b() {
            return (int) ((((long) this.i) + this.j) - this.k);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean c() {
            return (((long) this.i) + this.j) - this.k == ((long) this.e);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final void f(int i) {
            this.g = i;
            int i2 = this.e + this.f;
            this.e = i2;
            if (i2 <= i) {
                this.f = 0;
                return;
            }
            int i3 = i2 - i;
            this.f = i3;
            this.e = i2 - i3;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int g(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.e();
            }
            int iB = i + b();
            int i2 = this.g;
            if (iB > i2) {
                throw InvalidProtocolBufferException.g();
            }
            this.g = iB;
            int i3 = this.e + this.f;
            this.e = i3;
            if (i3 <= iB) {
                this.f = 0;
                return i2;
            }
            int i4 = i3 - iB;
            this.f = i4;
            this.e = i3 - i4;
            return i2;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean h() {
            return H() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final ByteString i() throws InvalidProtocolBufferException {
            int iG = G();
            if (iG > 0) {
                long j = iG;
                long j2 = this.l;
                long j3 = this.j;
                if (j <= j2 - j3) {
                    byte[] bArr = new byte[iG];
                    UnsafeUtil.c.c(j3, bArr, 0L, j);
                    this.j += j;
                    ByteString byteString = ByteString.g;
                    return new ByteString.LiteralByteString(bArr);
                }
            }
            if (iG > 0 && iG <= J()) {
                byte[] bArr2 = new byte[iG];
                D(iG, bArr2);
                ByteString byteString2 = ByteString.g;
                return new ByteString.LiteralByteString(bArr2);
            }
            if (iG == 0) {
                return ByteString.g;
            }
            if (iG < 0) {
                throw InvalidProtocolBufferException.e();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final double j() {
            return Double.longBitsToDouble(F());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int k() {
            return G();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int l() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long m() {
            return F();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final float n() {
            return Float.intBitsToFloat(E());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int o() {
            return G();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long p() {
            return H();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int q() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long r() {
            return F();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int s() {
            int iG = G();
            return (-(iG & 1)) ^ (iG >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long t() {
            long jH = H();
            return (-(jH & 1)) ^ (jH >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final String u() throws InvalidProtocolBufferException {
            int iG = G();
            if (iG > 0) {
                long j = iG;
                long j2 = this.l;
                long j3 = this.j;
                if (j <= j2 - j3) {
                    byte[] bArr = new byte[iG];
                    UnsafeUtil.c.c(j3, bArr, 0L, j);
                    String str = new String(bArr, Internal.a);
                    this.j += j;
                    return str;
                }
            }
            if (iG > 0 && iG <= J()) {
                byte[] bArr2 = new byte[iG];
                D(iG, bArr2);
                return new String(bArr2, Internal.a);
            }
            if (iG == 0) {
                return "";
            }
            if (iG < 0) {
                throw InvalidProtocolBufferException.e();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final String v() throws InvalidProtocolBufferException {
            int iG = G();
            if (iG > 0) {
                long j = iG;
                long j2 = this.l;
                long j3 = this.j;
                if (j <= j2 - j3) {
                    String strC = Utf8.c(this.d, (int) (j3 - this.k), iG);
                    this.j += j;
                    return strC;
                }
            }
            if (iG >= 0 && iG <= J()) {
                byte[] bArr = new byte[iG];
                D(iG, bArr);
                return Utf8.a.a(bArr, 0, iG);
            }
            if (iG == 0) {
                return "";
            }
            if (iG <= 0) {
                throw InvalidProtocolBufferException.e();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int w() throws InvalidProtocolBufferException {
            if (c()) {
                this.h = 0;
                return 0;
            }
            int iG = G();
            this.h = iG;
            if ((iG >>> 3) != 0) {
                return iG;
            }
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int x() {
            return G();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long y() {
            return H();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean z(int i) throws InvalidProtocolBufferException {
            int i2 = i & 7;
            if (i2 == 0) {
                for (int i3 = 0; i3 < 10; i3++) {
                    if (C() >= 0) {
                        return true;
                    }
                }
                throw InvalidProtocolBufferException.d();
            }
            if (i2 == 1) {
                K(8);
                return true;
            }
            if (i2 == 2) {
                K(G());
                return true;
            }
            if (i2 == 3) {
                A();
                a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            K(4);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class StreamDecoder extends CodedInputStream {
        public final InputStream c;
        public final byte[] d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j = Integer.MAX_VALUE;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public interface RefillCallback {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public class SkippedDataSink implements RefillCallback {
        }

        public StreamDecoder(InputStream inputStream) {
            Internal.a(inputStream, "input");
            this.c = inputStream;
            this.d = new byte[4096];
            this.e = 0;
            this.g = 0;
            this.i = 0;
        }

        public final byte[] B(int i) throws IOException {
            byte[] bArrC = C(i);
            if (bArrC != null) {
                return bArrC;
            }
            int i2 = this.g;
            int i3 = this.e;
            int length = i3 - i2;
            this.i += i3;
            this.g = 0;
            this.e = 0;
            ArrayList arrayListD = D(i - length);
            byte[] bArr = new byte[i];
            System.arraycopy(this.d, i2, bArr, 0, length);
            int size = arrayListD.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayListD.get(i4);
                i4++;
                byte[] bArr2 = (byte[]) obj;
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        public final byte[] C(int i) throws IOException {
            if (i == 0) {
                return Internal.b;
            }
            if (i < 0) {
                throw InvalidProtocolBufferException.e();
            }
            int i2 = this.i;
            int i3 = this.g;
            int i4 = i2 + i3 + i;
            if (i4 - Integer.MAX_VALUE > 0) {
                throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            int i5 = this.j;
            if (i4 > i5) {
                L((i5 - i2) - i3);
                throw InvalidProtocolBufferException.g();
            }
            int i6 = this.e - i3;
            int i7 = i - i6;
            InputStream inputStream = this.c;
            if (i7 >= 4096) {
                try {
                    if (i7 > inputStream.available()) {
                        return null;
                    }
                } catch (InvalidProtocolBufferException e) {
                    e.f = true;
                    throw e;
                }
            }
            byte[] bArr = new byte[i];
            System.arraycopy(this.d, this.g, bArr, 0, i6);
            this.i += this.e;
            this.g = 0;
            this.e = 0;
            while (i6 < i) {
                try {
                    int i8 = inputStream.read(bArr, i6, i - i6);
                    if (i8 == -1) {
                        throw InvalidProtocolBufferException.g();
                    }
                    this.i += i8;
                    i6 += i8;
                } catch (InvalidProtocolBufferException e2) {
                    e2.f = true;
                    throw e2;
                }
            }
            return bArr;
        }

        public final ArrayList D(int i) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i > 0) {
                int iMin = Math.min(i, 4096);
                byte[] bArr = new byte[iMin];
                int i2 = 0;
                while (i2 < iMin) {
                    int i3 = this.c.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw InvalidProtocolBufferException.g();
                    }
                    this.i += i3;
                    i2 += i3;
                }
                i -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public final int E() throws InvalidProtocolBufferException {
            int i = this.g;
            if (this.e - i < 4) {
                K(4);
                i = this.g;
            }
            this.g = i + 4;
            byte[] bArr = this.d;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        public final long F() throws InvalidProtocolBufferException {
            int i = this.g;
            if (this.e - i < 8) {
                K(8);
                i = this.g;
            }
            this.g = i + 8;
            byte[] bArr = this.d;
            return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
        }

        public final int G() {
            int i;
            int i2 = this.g;
            int i3 = this.e;
            if (i3 != i2) {
                int i4 = i2 + 1;
                byte[] bArr = this.d;
                byte b = bArr[i2];
                if (b >= 0) {
                    this.g = i4;
                    return b;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << 14) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << 21);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b2 = bArr[i9];
                                int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                                if (b2 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    int i12 = i2 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i12;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.g = i5;
                    return i;
                }
            }
            return (int) I();
        }

        public final long H() {
            long j;
            long j2;
            long j3;
            long j4;
            int i = this.g;
            int i2 = this.e;
            if (i2 != i) {
                int i3 = i + 1;
                byte[] bArr = this.d;
                byte b = bArr[i];
                if (b >= 0) {
                    this.g = i3;
                    return b;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << 14) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << 21);
                            if (i9 < 0) {
                                j4 = (-2080896) ^ i9;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (((long) bArr[i8]) << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    i8 = i + 6;
                                    long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (((long) bArr[i8]) << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i8 = i + 8;
                                            j7 = j6 ^ (((long) bArr[i4]) << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (((long) bArr[i8]) << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    int i10 = i + 10;
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i10;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j4 = j2 ^ j7;
                                }
                                j = j3 ^ j6;
                            }
                            i4 = i8;
                            j = j4;
                        }
                    }
                    this.g = i4;
                    return j;
                }
            }
            return I();
        }

        public final long I() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                if (this.g == this.e) {
                    K(1);
                }
                int i2 = this.g;
                this.g = i2 + 1;
                byte b = this.d[i2];
                j |= ((long) (b & 127)) << i;
                if ((b & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.d();
        }

        public final void J() {
            int i = this.e + this.f;
            this.e = i;
            int i2 = this.i + i;
            int i3 = this.j;
            if (i2 <= i3) {
                this.f = 0;
                return;
            }
            int i4 = i2 - i3;
            this.f = i4;
            this.e = i - i4;
        }

        public final void K(int i) throws InvalidProtocolBufferException {
            if (M(i)) {
                return;
            }
            if (i <= (Integer.MAX_VALUE - this.i) - this.g) {
                throw InvalidProtocolBufferException.g();
            }
            throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }

        public final void L(int i) throws InvalidProtocolBufferException {
            int i2 = this.e;
            int i3 = this.g;
            if (i <= i2 - i3 && i >= 0) {
                this.g = i3 + i;
                return;
            }
            InputStream inputStream = this.c;
            if (i < 0) {
                throw InvalidProtocolBufferException.e();
            }
            int i4 = this.i;
            int i5 = i4 + i3;
            int i6 = i5 + i;
            int i7 = this.j;
            if (i6 > i7) {
                L((i7 - i4) - i3);
                throw InvalidProtocolBufferException.g();
            }
            this.i = i5;
            int i8 = i2 - i3;
            this.e = 0;
            this.g = 0;
            while (i8 < i) {
                long j = i - i8;
                try {
                    try {
                        long jSkip = inputStream.skip(j);
                        if (jSkip < 0 || jSkip > j) {
                            throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                        }
                        if (jSkip == 0) {
                            break;
                        } else {
                            i8 += (int) jSkip;
                        }
                    } catch (InvalidProtocolBufferException e) {
                        e.f = true;
                        throw e;
                    }
                } catch (Throwable th) {
                    this.i += i8;
                    J();
                    throw th;
                }
            }
            this.i += i8;
            J();
            if (i8 >= i) {
                return;
            }
            int i9 = this.e;
            int i10 = i9 - this.g;
            this.g = i9;
            K(1);
            while (true) {
                int i11 = i - i10;
                int i12 = this.e;
                if (i11 <= i12) {
                    this.g = i11;
                    return;
                } else {
                    i10 += i12;
                    this.g = i12;
                    K(1);
                }
            }
        }

        public final boolean M(int i) throws IOException {
            InputStream inputStream = this.c;
            int i2 = this.g;
            int i3 = i2 + i;
            int i4 = this.e;
            if (i3 <= i4) {
                j.m(e3.j("refillBuffer() called when ", i, " bytes were already available in buffer"));
                return false;
            }
            int i5 = this.i;
            if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.j) {
                byte[] bArr = this.d;
                if (i2 > 0) {
                    if (i4 > i2) {
                        System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                    }
                    this.i += i2;
                    this.e -= i2;
                    this.g = 0;
                }
                int i6 = this.e;
                try {
                    int i7 = inputStream.read(bArr, i6, Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.i) - i6));
                    if (i7 == 0 || i7 < -1 || i7 > bArr.length) {
                        throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i7 + "\nThe InputStream implementation is buggy.");
                    }
                    if (i7 > 0) {
                        this.e += i7;
                        J();
                        if (this.e >= i) {
                            return true;
                        }
                        return M(i);
                    }
                } catch (InvalidProtocolBufferException e) {
                    e.f = true;
                    throw e;
                }
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final void a(int i) throws InvalidProtocolBufferException {
            if (this.h != i) {
                throw InvalidProtocolBufferException.a();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int b() {
            return this.i + this.g;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean c() {
            return this.g == this.e && !M(1);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final void f(int i) {
            this.j = i;
            J();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int g(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.e();
            }
            int i2 = this.i + this.g + i;
            if (i2 < 0) {
                throw InvalidProtocolBufferException.f();
            }
            int i3 = this.j;
            if (i2 > i3) {
                throw InvalidProtocolBufferException.g();
            }
            this.j = i2;
            J();
            return i3;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean h() {
            return H() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final ByteString i() throws IOException {
            int iG = G();
            int i = this.e;
            int i2 = this.g;
            int i3 = i - i2;
            byte[] bArr = this.d;
            if (iG <= i3 && iG > 0) {
                ByteString byteStringH = ByteString.h(bArr, i2, iG);
                this.g += iG;
                return byteStringH;
            }
            if (iG == 0) {
                return ByteString.g;
            }
            if (iG < 0) {
                throw InvalidProtocolBufferException.e();
            }
            byte[] bArrC = C(iG);
            if (bArrC != null) {
                return ByteString.h(bArrC, 0, bArrC.length);
            }
            int i4 = this.g;
            int i5 = this.e;
            int length = i5 - i4;
            this.i += i5;
            this.g = 0;
            this.e = 0;
            ArrayList arrayListD = D(iG - length);
            byte[] bArr2 = new byte[iG];
            System.arraycopy(bArr, i4, bArr2, 0, length);
            int size = arrayListD.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayListD.get(i6);
                i6++;
                byte[] bArr3 = (byte[]) obj;
                System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
                length += bArr3.length;
            }
            ByteString byteString = ByteString.g;
            return new ByteString.LiteralByteString(bArr2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final double j() {
            return Double.longBitsToDouble(F());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int k() {
            return G();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int l() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long m() {
            return F();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final float n() {
            return Float.intBitsToFloat(E());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int o() {
            return G();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long p() {
            return H();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int q() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long r() {
            return F();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int s() {
            int iG = G();
            return (-(iG & 1)) ^ (iG >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long t() {
            long jH = H();
            return (-(jH & 1)) ^ (jH >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final String u() throws InvalidProtocolBufferException {
            int iG = G();
            byte[] bArr = this.d;
            if (iG > 0) {
                int i = this.e;
                int i2 = this.g;
                if (iG <= i - i2) {
                    String str = new String(bArr, i2, iG, Internal.a);
                    this.g += iG;
                    return str;
                }
            }
            if (iG == 0) {
                return "";
            }
            if (iG < 0) {
                throw InvalidProtocolBufferException.e();
            }
            if (iG > this.e) {
                return new String(B(iG), Internal.a);
            }
            K(iG);
            String str2 = new String(bArr, this.g, iG, Internal.a);
            this.g += iG;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final String v() throws IOException {
            int iG = G();
            int i = this.g;
            int i2 = this.e;
            int i3 = i2 - i;
            byte[] bArrB = this.d;
            if (iG <= i3 && iG > 0) {
                this.g = i + iG;
            } else {
                if (iG == 0) {
                    return "";
                }
                if (iG < 0) {
                    throw InvalidProtocolBufferException.e();
                }
                i = 0;
                if (iG <= i2) {
                    K(iG);
                    this.g = iG;
                } else {
                    bArrB = B(iG);
                }
            }
            return Utf8.a.a(bArrB, i, iG);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int w() throws InvalidProtocolBufferException {
            if (c()) {
                this.h = 0;
                return 0;
            }
            int iG = G();
            this.h = iG;
            if ((iG >>> 3) != 0) {
                return iG;
            }
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int x() {
            return G();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long y() {
            return H();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean z(int i) throws InvalidProtocolBufferException {
            int i2 = i & 7;
            int i3 = 0;
            if (i2 != 0) {
                if (i2 == 1) {
                    L(8);
                    return true;
                }
                if (i2 == 2) {
                    L(G());
                    return true;
                }
                if (i2 == 3) {
                    A();
                    a(((i >>> 3) << 3) | 4);
                    return true;
                }
                if (i2 == 4) {
                    return false;
                }
                if (i2 != 5) {
                    throw InvalidProtocolBufferException.c();
                }
                L(4);
                return true;
            }
            int i4 = this.e - this.g;
            byte[] bArr = this.d;
            if (i4 >= 10) {
                while (i3 < 10) {
                    int i5 = this.g;
                    this.g = i5 + 1;
                    if (bArr[i5] < 0) {
                        i3++;
                    }
                }
                throw InvalidProtocolBufferException.d();
            }
            while (i3 < 10) {
                if (this.g == this.e) {
                    K(1);
                }
                int i6 = this.g;
                this.g = i6 + 1;
                if (bArr[i6] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.d();
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class UnsafeDirectNioDecoder extends CodedInputStream {
        public final ByteBuffer c;
        public final long d;
        public long e;
        public long f;
        public final long g;
        public int h;
        public int i;
        public int j = Integer.MAX_VALUE;

        public UnsafeDirectNioDecoder(ByteBuffer byteBuffer) {
            this.c = byteBuffer;
            long jB = UnsafeUtil.b(byteBuffer);
            this.d = jB;
            this.e = ((long) byteBuffer.limit()) + jB;
            long jPosition = jB + ((long) byteBuffer.position());
            this.f = jPosition;
            this.g = jPosition;
        }

        public final int B() throws InvalidProtocolBufferException {
            long j = this.f;
            if (this.e - j < 4) {
                throw InvalidProtocolBufferException.g();
            }
            this.f = 4 + j;
            UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.c;
            return ((memoryAccessor.f(j + 3) & 255) << 24) | (memoryAccessor.f(j) & 255) | ((memoryAccessor.f(1 + j) & 255) << 8) | ((memoryAccessor.f(2 + j) & 255) << 16);
        }

        public final long C() throws InvalidProtocolBufferException {
            long j = this.f;
            if (this.e - j < 8) {
                throw InvalidProtocolBufferException.g();
            }
            this.f = 8 + j;
            UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.c;
            return ((((long) memoryAccessor.f(j + 7)) & 255) << 56) | (((long) memoryAccessor.f(j)) & 255) | ((((long) memoryAccessor.f(1 + j)) & 255) << 8) | ((((long) memoryAccessor.f(2 + j)) & 255) << 16) | ((((long) memoryAccessor.f(3 + j)) & 255) << 24) | ((((long) memoryAccessor.f(4 + j)) & 255) << 32) | ((((long) memoryAccessor.f(5 + j)) & 255) << 40) | ((((long) memoryAccessor.f(6 + j)) & 255) << 48);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0099 A[PHI: r6
  0x0099: PHI (r6v7 long) = (r6v6 long), (r6v8 long), (r6v10 long) binds: [B:25:0x006d, B:29:0x0080, B:33:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
        
            if (r4.f(r8) < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int D() {
            /*
                r12 = this;
                long r0 = r12.f
                long r2 = r12.e
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L93
            La:
                r2 = 1
                long r2 = r2 + r0
                androidx.datastore.preferences.protobuf.UnsafeUtil$MemoryAccessor r4 = androidx.datastore.preferences.protobuf.UnsafeUtil.c
                byte r5 = r4.f(r0)
                if (r5 < 0) goto L18
                r12.f = r2
                return r5
            L18:
                long r6 = r12.e
                long r6 = r6 - r2
                r8 = 9
                int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r6 >= 0) goto L23
                goto L93
            L23:
                r6 = 2
                long r6 = r6 + r0
                byte r2 = r4.f(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r5
                if (r2 >= 0) goto L33
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto La0
            L33:
                r10 = 3
                long r10 = r10 + r0
                byte r3 = r4.f(r6)
                int r3 = r3 << 14
                r2 = r2 ^ r3
                if (r2 < 0) goto L43
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L41:
                r6 = r10
                goto La0
            L43:
                r5 = 4
                long r6 = r0 + r5
                byte r3 = r4.f(r10)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L55
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto La0
            L55:
                r10 = 5
                long r10 = r10 + r0
                byte r3 = r4.f(r6)
                int r5 = r3 << 28
                r2 = r2 ^ r5
                r5 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r5
                if (r3 >= 0) goto L9e
                r5 = 6
                long r6 = r0 + r5
                byte r3 = r4.f(r10)
                if (r3 >= 0) goto L99
                r10 = 7
                long r10 = r10 + r0
                byte r3 = r4.f(r6)
                if (r3 >= 0) goto L9e
                r5 = 8
                long r6 = r0 + r5
                byte r3 = r4.f(r10)
                if (r3 >= 0) goto L99
                long r8 = r8 + r0
                byte r3 = r4.f(r6)
                if (r3 >= 0) goto L9b
                r5 = 10
                long r6 = r0 + r5
                byte r0 = r4.f(r8)
                if (r0 >= 0) goto L99
            L93:
                long r0 = r12.F()
                int r12 = (int) r0
                return r12
            L99:
                r0 = r2
                goto La0
            L9b:
                r0 = r2
                r6 = r8
                goto La0
            L9e:
                r0 = r2
                goto L41
            La0:
                r12.f = r6
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.CodedInputStream.UnsafeDirectNioDecoder.D():int");
        }

        public final long E() {
            long j;
            long j2;
            long j3;
            int i;
            long j4 = this.f;
            if (this.e != j4) {
                long j5 = 1 + j4;
                UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.c;
                byte bF = memoryAccessor.f(j4);
                if (bF >= 0) {
                    this.f = j5;
                    return bF;
                }
                if (this.e - j5 >= 9) {
                    long j6 = 2 + j4;
                    int iF = (memoryAccessor.f(j5) << 7) ^ bF;
                    if (iF >= 0) {
                        long j7 = 3 + j4;
                        int iF2 = iF ^ (memoryAccessor.f(j6) << 14);
                        if (iF2 < 0) {
                            j6 = j4 + 4;
                            int iF3 = iF2 ^ (memoryAccessor.f(j7) << 21);
                            if (iF3 < 0) {
                                i = (-2080896) ^ iF3;
                            } else {
                                j7 = 5 + j4;
                                long jF = ((long) iF3) ^ (((long) memoryAccessor.f(j6)) << 28);
                                if (jF >= 0) {
                                    j3 = 266354560;
                                } else {
                                    long j8 = 6 + j4;
                                    long jF2 = jF ^ (((long) memoryAccessor.f(j7)) << 35);
                                    if (jF2 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        j7 = 7 + j4;
                                        jF = jF2 ^ (((long) memoryAccessor.f(j8)) << 42);
                                        if (jF >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            j8 = 8 + j4;
                                            jF2 = jF ^ (((long) memoryAccessor.f(j7)) << 49);
                                            if (jF2 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                long j9 = j4 + 9;
                                                long jF3 = (jF2 ^ (((long) memoryAccessor.f(j8)) << 56)) ^ 71499008037633920L;
                                                if (jF3 < 0) {
                                                    long j10 = j4 + 10;
                                                    if (memoryAccessor.f(j9) >= 0) {
                                                        j6 = j10;
                                                        j = jF3;
                                                    }
                                                } else {
                                                    j = jF3;
                                                    j6 = j9;
                                                }
                                            }
                                        }
                                    }
                                    j = j2 ^ jF2;
                                    j6 = j8;
                                }
                                j = j3 ^ jF;
                            }
                            this.f = j6;
                            return j;
                        }
                        j = iF2 ^ 16256;
                        j6 = j7;
                        this.f = j6;
                        return j;
                    }
                    i = iF ^ (-128);
                    j = i;
                    this.f = j6;
                    return j;
                }
            }
            return F();
        }

        public final long F() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                long j2 = this.f;
                if (j2 == this.e) {
                    throw InvalidProtocolBufferException.g();
                }
                this.f = 1 + j2;
                byte bF = UnsafeUtil.c.f(j2);
                j |= ((long) (bF & 127)) << i;
                if ((bF & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.d();
        }

        public final void G() {
            long j = this.e + ((long) this.h);
            this.e = j;
            int i = (int) (j - this.g);
            int i2 = this.j;
            if (i <= i2) {
                this.h = 0;
                return;
            }
            int i3 = i - i2;
            this.h = i3;
            this.e = j - ((long) i3);
        }

        public final void H(int i) throws InvalidProtocolBufferException {
            if (i >= 0) {
                long j = this.e;
                long j2 = this.f;
                if (i <= ((int) (j - j2))) {
                    this.f = j2 + ((long) i);
                    return;
                }
            }
            if (i >= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.e();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final void a(int i) throws InvalidProtocolBufferException {
            if (this.i != i) {
                throw InvalidProtocolBufferException.a();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int b() {
            return (int) (this.f - this.g);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean c() {
            return this.f == this.e;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final void f(int i) {
            this.j = i;
            G();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int g(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.e();
            }
            int iB = i + b();
            int i2 = this.j;
            if (iB > i2) {
                throw InvalidProtocolBufferException.g();
            }
            this.j = iB;
            G();
            return i2;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean h() {
            return E() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final ByteString i() throws InvalidProtocolBufferException {
            int iD = D();
            if (iD > 0) {
                long j = this.e;
                long j2 = this.f;
                if (iD <= ((int) (j - j2))) {
                    byte[] bArr = new byte[iD];
                    long j3 = iD;
                    UnsafeUtil.c.c(j2, bArr, 0L, j3);
                    this.f += j3;
                    ByteString byteString = ByteString.g;
                    return new ByteString.LiteralByteString(bArr);
                }
            }
            if (iD == 0) {
                return ByteString.g;
            }
            if (iD < 0) {
                throw InvalidProtocolBufferException.e();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final double j() {
            return Double.longBitsToDouble(C());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int k() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int l() {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long m() {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final float n() {
            return Float.intBitsToFloat(B());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int o() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long p() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int q() {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long r() {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int s() {
            int iD = D();
            return (-(iD & 1)) ^ (iD >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long t() {
            long jE = E();
            return (-(jE & 1)) ^ (jE >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final String u() throws InvalidProtocolBufferException {
            int iD = D();
            if (iD > 0) {
                long j = this.e;
                long j2 = this.f;
                if (iD <= ((int) (j - j2))) {
                    byte[] bArr = new byte[iD];
                    long j3 = iD;
                    UnsafeUtil.c.c(j2, bArr, 0L, j3);
                    String str = new String(bArr, Internal.a);
                    this.f += j3;
                    return str;
                }
            }
            if (iD == 0) {
                return "";
            }
            if (iD < 0) {
                throw InvalidProtocolBufferException.e();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final String v() throws InvalidProtocolBufferException {
            int iD = D();
            if (iD > 0) {
                long j = this.e;
                long j2 = this.f;
                if (iD <= ((int) (j - j2))) {
                    String strC = Utf8.c(this.c, (int) (j2 - this.d), iD);
                    this.f += (long) iD;
                    return strC;
                }
            }
            if (iD == 0) {
                return "";
            }
            if (iD <= 0) {
                throw InvalidProtocolBufferException.e();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int w() throws InvalidProtocolBufferException {
            if (c()) {
                this.i = 0;
                return 0;
            }
            int iD = D();
            this.i = iD;
            if ((iD >>> 3) != 0) {
                return iD;
            }
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final int x() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final long y() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedInputStream
        public final boolean z(int i) throws InvalidProtocolBufferException {
            int i2 = i & 7;
            int i3 = 0;
            if (i2 != 0) {
                if (i2 == 1) {
                    H(8);
                    return true;
                }
                if (i2 == 2) {
                    H(D());
                    return true;
                }
                if (i2 == 3) {
                    A();
                    a(((i >>> 3) << 3) | 4);
                    return true;
                }
                if (i2 == 4) {
                    return false;
                }
                if (i2 != 5) {
                    throw InvalidProtocolBufferException.c();
                }
                H(4);
                return true;
            }
            if (((int) (this.e - this.f)) >= 10) {
                while (i3 < 10) {
                    long j = this.f;
                    this.f = j + 1;
                    if (UnsafeUtil.c.f(j) < 0) {
                        i3++;
                    }
                }
                throw InvalidProtocolBufferException.d();
            }
            while (i3 < 10) {
                long j2 = this.f;
                if (j2 == this.e) {
                    throw InvalidProtocolBufferException.g();
                }
                this.f = j2 + 1;
                if (UnsafeUtil.c.f(j2) < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.d();
            return true;
        }
    }

    public static CodedInputStream d(InputStream inputStream) {
        if (inputStream != null) {
            return new StreamDecoder(inputStream);
        }
        byte[] bArr = Internal.b;
        return e(bArr, 0, bArr.length, false);
    }

    public static CodedInputStream e(byte[] bArr, int i, int i2, boolean z) {
        ArrayDecoder arrayDecoder = new ArrayDecoder(bArr, i, i2, z);
        try {
            arrayDecoder.g(i2);
            return arrayDecoder;
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void A() throws InvalidProtocolBufferException {
        boolean z;
        do {
            int iW = w();
            if (iW == 0) {
                return;
            }
            int i = this.a;
            if (i >= 100) {
                throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.a = i + 1;
            z = z(iW);
            this.a--;
        } while (z);
    }

    public abstract void a(int i);

    public abstract int b();

    public abstract boolean c();

    public abstract void f(int i);

    public abstract int g(int i);

    public abstract boolean h();

    public abstract ByteString i();

    public abstract double j();

    public abstract int k();

    public abstract int l();

    public abstract long m();

    public abstract float n();

    public abstract int o();

    public abstract long p();

    public abstract int q();

    public abstract long r();

    public abstract int s();

    public abstract long t();

    public abstract String u();

    public abstract String v();

    public abstract int w();

    public abstract int x();

    public abstract long y();

    public abstract boolean z(int i);
}
