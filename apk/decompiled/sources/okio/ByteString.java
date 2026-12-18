package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okio.internal.ByteStringNonJs;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lokio/ByteString;", "Ljava/io/Serializable;", "", "Companion", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class ByteString implements Serializable, Comparable<ByteString> {
    public static final ByteString i = new ByteString(new byte[0]);
    public final byte[] f;
    public transient int g;
    public transient String h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lokio/ByteString$Companion;", "", "", "serialVersionUID", "J", "Lokio/ByteString;", "EMPTY", "Lokio/ByteString;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static ByteString a(String str) {
            if (str.length() % 2 != 0) {
                j.v("Unexpected hex string: ".concat(str));
                return null;
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (ByteStringNonJs.a(str.charAt(i2 + 1)) + (ByteStringNonJs.a(str.charAt(i2)) << 4));
            }
            return new ByteString(bArr);
        }

        public static ByteString b(String str) {
            str.getClass();
            byte[] bytes = str.getBytes(Charsets.a);
            bytes.getClass();
            ByteString byteString = new ByteString(bytes);
            byteString.h = str;
            return byteString;
        }

        public static ByteString c(byte[] bArr) {
            int length = bArr.length;
            SegmentedByteString.b(bArr.length, 0L, length);
            return new ByteString(ArraysKt.r(bArr, 0, length));
        }
    }

    public ByteString(byte[] bArr) {
        bArr.getClass();
        this.f = bArr;
    }

    public static int i(ByteString byteString, ByteString byteString2) {
        byteString.getClass();
        byteString2.getClass();
        return byteString.h(0, byteString2.getF());
    }

    public static int m(ByteString byteString, ByteString byteString2) {
        int iD = byteString.d();
        byteString.getClass();
        byteString2.getClass();
        return byteString.l(iD, byteString2.getF());
    }

    public static ByteString r(ByteString byteString, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = byteString.d();
        }
        return byteString.q(i2, i3);
    }

    public String a() {
        byte[] bArr = Base64.a;
        byte[] bArr2 = this.f;
        bArr2.getClass();
        bArr.getClass();
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length = bArr2.length - (bArr2.length % 3);
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            byte b = bArr2[i2];
            int i4 = i2 + 2;
            byte b2 = bArr2[i2 + 1];
            i2 += 3;
            byte b3 = bArr2[i4];
            bArr3[i3] = bArr[(b & 255) >> 2];
            bArr3[i3 + 1] = bArr[((b & 3) << 4) | ((b2 & 255) >> 4)];
            int i5 = i3 + 3;
            bArr3[i3 + 2] = bArr[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
            i3 += 4;
            bArr3[i5] = bArr[b3 & 63];
        }
        int length2 = bArr2.length - length;
        if (length2 == 1) {
            byte b4 = bArr2[i2];
            bArr3[i3] = bArr[(b4 & 255) >> 2];
            bArr3[i3 + 1] = bArr[(b4 & 3) << 4];
            bArr3[i3 + 2] = 61;
            bArr3[i3 + 3] = 61;
        } else if (length2 == 2) {
            int i6 = i2 + 1;
            byte b5 = bArr2[i2];
            byte b6 = bArr2[i6];
            bArr3[i3] = bArr[(b5 & 255) >> 2];
            bArr3[i3 + 1] = bArr[((b5 & 3) << 4) | ((b6 & 255) >> 4)];
            bArr3[i3 + 2] = bArr[(b6 & 15) << 2];
            bArr3[i3 + 3] = 61;
        }
        return new String(bArr3, Charsets.a);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ByteString byteString) {
        byteString.getClass();
        int iD = d();
        int iD2 = byteString.d();
        int iMin = Math.min(iD, iD2);
        for (int i2 = 0; i2 < iMin; i2++) {
            int iK = k(i2) & 255;
            int iK2 = byteString.k(i2) & 255;
            if (iK != iK2) {
                return iK < iK2 ? -1 : 1;
            }
        }
        if (iD == iD2) {
            return 0;
        }
        return iD < iD2 ? -1 : 1;
    }

    public ByteString c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f, 0, d());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new ByteString(bArrDigest);
    }

    public int d() {
        return this.f.length;
    }

    public String e() {
        byte[] bArr = this.f;
        char[] cArr = new char[bArr.length * 2];
        int i2 = 0;
        for (byte b : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = okio.internal.ByteString.a;
            cArr[i2] = cArr2[(b >> 4) & 15];
            i2 += 2;
            cArr[i3] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            int iD = byteString.d();
            byte[] bArr = this.f;
            if (iD == bArr.length && byteString.n(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public int h(int i2, byte[] bArr) {
        bArr.getClass();
        byte[] bArr2 = this.f;
        int length = bArr2.length - bArr.length;
        int iMax = Math.max(i2, 0);
        if (iMax > length) {
            return -1;
        }
        while (!SegmentedByteString.a(iMax, 0, bArr.length, bArr2, bArr)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public int hashCode() {
        int i2 = this.g;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Arrays.hashCode(this.f);
        this.g = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public byte[] getF() {
        return this.f;
    }

    public byte k(int i2) {
        return this.f[i2];
    }

    public int l(int i2, byte[] bArr) {
        bArr.getClass();
        byte[] bArr2 = this.f;
        for (int iMin = Math.min(i2, bArr2.length - bArr.length); -1 < iMin; iMin--) {
            if (SegmentedByteString.a(iMin, 0, bArr.length, bArr2, bArr)) {
                return iMin;
            }
        }
        return -1;
    }

    public boolean n(int i2, int i3, int i4, byte[] bArr) {
        bArr.getClass();
        if (i2 < 0) {
            return false;
        }
        byte[] bArr2 = this.f;
        return i2 <= bArr2.length - i4 && i3 >= 0 && i3 <= bArr.length - i4 && SegmentedByteString.a(i2, i3, i4, bArr2, bArr);
    }

    public boolean o(int i2, ByteString byteString, int i3) {
        byteString.getClass();
        return byteString.n(0, i2, i3, this.f);
    }

    public String p(Charset charset) {
        charset.getClass();
        return new String(this.f, charset);
    }

    public ByteString q(int i2, int i3) {
        if (i2 < 0) {
            j.x("beginIndex < 0");
            return null;
        }
        byte[] bArr = this.f;
        if (i3 > bArr.length) {
            j.v(l.n(new StringBuilder("endIndex > length("), bArr.length, ')'));
            return null;
        }
        if (i3 - i2 >= 0) {
            return (i2 == 0 && i3 == bArr.length) ? this : new ByteString(ArraysKt.r(bArr, i2, i3));
        }
        j.x("endIndex < beginIndex");
        return null;
    }

    public ByteString s() {
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f;
            if (i2 >= bArr.length) {
                return this;
            }
            byte b = bArr[i2];
            if (b >= 65 && b <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                bArrCopyOf[i2] = (byte) (b + 32);
                for (int i3 = i2 + 1; i3 < bArrCopyOf.length; i3++) {
                    byte b2 = bArrCopyOf[i3];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i3] = (byte) (b2 + 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
            i2++;
        }
    }

    public byte[] t() {
        byte[] bArr = this.f;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:179:0x01b6 A[EDGE_INSN: B:179:0x01b6->B:180:0x01b7 BREAK  A[LOOP:0: B:7:0x000e->B:241:0x000e]] */
    public String toString() {
        byte b;
        int i2;
        ByteString byteString = this;
        byte[] bArr = byteString.f;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        loop0: while (i3 < length) {
            byte b2 = bArr[i3];
            if (b2 < 0) {
                if ((b2 >> 5) != -2) {
                    if ((b2 >> 4) != -2) {
                        if ((b2 >> 3) != -2) {
                            if (i5 == 64) {
                                break;
                            }
                            i4 = -1;
                            break;
                        }
                        int i6 = i3 + 3;
                        if (length > i6) {
                            byte b3 = bArr[i3 + 1];
                            if ((b3 & 192) != 128) {
                                if (i5 == 64) {
                                    break;
                                }
                                i4 = -1;
                                break;
                            }
                            byte b4 = bArr[i3 + 2];
                            if ((b4 & 192) != 128) {
                                if (i5 == 64) {
                                    break;
                                }
                                i4 = -1;
                                break;
                            }
                            byte b5 = bArr[i6];
                            if ((b5 & 192) != 128) {
                                if (i5 == 64) {
                                    break;
                                }
                                i4 = -1;
                                break;
                            }
                            int i7 = (((b5 ^ 3678080) ^ (b4 << 6)) ^ (b3 << 12)) ^ (b2 << 18);
                            if (i7 <= 1114111) {
                                if (55296 <= i7 && i7 < 57344) {
                                    if (i5 == 64) {
                                        break;
                                    }
                                    i4 = -1;
                                    break;
                                }
                                if (i7 >= 65536) {
                                    i2 = i5 + 1;
                                    if (i5 == 64) {
                                        break;
                                    }
                                    if ((i7 != 10 && i7 != 13 && ((i7 >= 0 && i7 < 32) || (127 <= i7 && i7 < 160))) || i7 == 65533) {
                                        i4 = -1;
                                        break;
                                    }
                                    i4 += i7 < 65536 ? 1 : 2;
                                    i3 += 4;
                                    i5 = i2;
                                } else {
                                    if (i5 == 64) {
                                        break;
                                    }
                                    i4 = -1;
                                    break;
                                }
                            } else {
                                if (i5 == 64) {
                                    break;
                                }
                                i4 = -1;
                                break;
                            }
                        } else {
                            if (i5 == 64) {
                                break;
                            }
                            i4 = -1;
                            break;
                        }
                    } else {
                        int i8 = i3 + 2;
                        if (length > i8) {
                            byte b6 = bArr[i3 + 1];
                            if ((b6 & 192) != 128) {
                                if (i5 == 64) {
                                    break;
                                }
                                i4 = -1;
                                break;
                            }
                            byte b7 = bArr[i8];
                            if ((b7 & 192) != 128) {
                                if (i5 == 64) {
                                    break;
                                }
                                i4 = -1;
                                break;
                            }
                            int i9 = ((b7 ^ (-123008)) ^ (b6 << 6)) ^ (b2 << 12);
                            if (i9 >= 2048) {
                                if (55296 <= i9 && i9 < 57344) {
                                    if (i5 == 64) {
                                        break;
                                    }
                                    i4 = -1;
                                    break;
                                }
                                i2 = i5 + 1;
                                if (i5 == 64) {
                                    break;
                                }
                                if ((i9 != 10 && i9 != 13 && ((i9 >= 0 && i9 < 32) || (127 <= i9 && i9 < 160))) || i9 == 65533) {
                                    i4 = -1;
                                    break;
                                }
                                i4 += i9 < 65536 ? 1 : 2;
                                i3 += 3;
                                i5 = i2;
                            } else {
                                if (i5 == 64) {
                                    break;
                                }
                                i4 = -1;
                                break;
                            }
                        } else {
                            if (i5 == 64) {
                                break;
                            }
                            i4 = -1;
                            break;
                        }
                    }
                } else {
                    int i10 = i3 + 1;
                    if (length > i10) {
                        byte b8 = bArr[i10];
                        if ((b8 & 192) != 128) {
                            if (i5 == 64) {
                                break;
                            }
                            i4 = -1;
                            break;
                        }
                        int i11 = (b8 ^ 3968) ^ (b2 << 6);
                        if (i11 >= 128) {
                            i2 = i5 + 1;
                            if (i5 == 64) {
                                break;
                            }
                            if ((i11 != 10 && i11 != 13 && ((i11 >= 0 && i11 < 32) || (127 <= i11 && i11 < 160))) || i11 == 65533) {
                                i4 = -1;
                                break;
                            }
                            i4 += i11 < 65536 ? 1 : 2;
                            i3 += 2;
                            i5 = i2;
                        } else {
                            if (i5 == 64) {
                                break;
                            }
                            i4 = -1;
                            break;
                        }
                    } else {
                        if (i5 == 64) {
                            break;
                        }
                        i4 = -1;
                        break;
                    }
                }
            } else {
                int i12 = i5 + 1;
                if (i5 == 64) {
                    break;
                }
                if ((b2 == 10 || b2 == 13 || ((b2 < 0 || b2 >= 32) && (127 > b2 || b2 >= 160))) && b2 != 65533) {
                    i4 += b2 < 65536 ? 1 : 2;
                    i3++;
                    while (true) {
                        i5 = i12;
                        if (i3 < length && (b = bArr[i3]) >= 0) {
                            i3++;
                            i12 = i5 + 1;
                            if (i5 == 64) {
                                break loop0;
                            }
                            if ((b == 10 || b == 13 || ((b < 0 || b >= 32) && (127 > b || b >= 160))) && b != 65533) {
                                i4 += b < 65536 ? 1 : 2;
                            }
                        }
                    }
                }
                i4 = -1;
                break;
            }
        }
        if (i4 != -1) {
            String strU = byteString.u();
            String strM = StringsKt.M(StringsKt.M(StringsKt.M(strU.substring(0, i4), "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i4 >= strU.length()) {
                return wa.c(']', "[text=", strM);
            }
            return "[size=" + bArr.length + " text=" + strM + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + byteString.e() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        if (64 > bArr.length) {
            j.v(l.n(new StringBuilder("endIndex > length("), bArr.length, ')'));
            return null;
        }
        if (64 != bArr.length) {
            byteString = new ByteString(ArraysKt.r(bArr, 0, 64));
        }
        sb.append(byteString.e());
        sb.append("…]");
        return sb.toString();
    }

    public final String u() {
        String str = this.h;
        if (str != null) {
            return str;
        }
        byte[] f = getF();
        f.getClass();
        String str2 = new String(f, Charsets.a);
        this.h = str2;
        return str2;
    }

    public void v(Buffer buffer, int i2) {
        buffer.write(this.f, 0, i2);
    }
}
