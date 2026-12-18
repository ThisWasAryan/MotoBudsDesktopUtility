package kotlinx.io.bytestring;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.l;
import defpackage.y5;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/io/bytestring/ByteString;", "", "Companion", "kotlinx-io-bytestring"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ByteString implements Comparable<ByteString> {
    public static final ByteString h = new ByteString(new byte[0]);
    public static final char[] i;
    public final byte[] f;
    public int g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/io/bytestring/ByteString$Companion;", "", "", "HEX_DIGITS", "[C", "kotlinx-io-bytestring"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        charArray.getClass();
        i = charArray;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ByteString(byte[] bArr, int i2, int i3) {
        this(ArraysKt.r(bArr, i2, i3));
        bArr.getClass();
    }

    public final byte a(int i2) {
        byte[] bArr = this.f;
        if (i2 >= 0 && i2 < bArr.length) {
            return bArr[i2];
        }
        y5.q(l.n(e3.p("index (", i2, ") is out of byte string bounds: [0.."), bArr.length, ')'));
        return (byte) 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(ByteString byteString) {
        ByteString byteString2 = byteString;
        byteString2.getClass();
        byte[] bArr = byteString2.f;
        if (byteString2 == this) {
            return 0;
        }
        byte[] bArr2 = this.f;
        int iMin = Math.min(bArr2.length, bArr.length);
        for (int i2 = 0; i2 < iMin; i2++) {
            int iB = Intrinsics.b(bArr2[i2] & 255, bArr[i2] & 255);
            if (iB != 0) {
                return iB;
            }
        }
        return Intrinsics.b(bArr2.length, bArr.length);
    }

    public final boolean equals(Object obj) {
        int i2;
        if (this == obj) {
            return true;
        }
        if (obj == null || ByteString.class != obj.getClass()) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        byte[] bArr = byteString.f;
        int length = bArr.length;
        byte[] bArr2 = this.f;
        if (length != bArr2.length) {
            return false;
        }
        int i3 = byteString.g;
        if (i3 == 0 || (i2 = this.g) == 0 || i3 == i2) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.g;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Arrays.hashCode(this.f);
        this.g = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        byte[] bArr = this.f;
        if (bArr.length == 0) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(bArr.length);
        StringBuilder sb = new StringBuilder((bArr.length * 2) + strValueOf.length() + 22);
        sb.append("ByteString(size=");
        sb.append(strValueOf);
        sb.append(" hex=");
        for (byte b : bArr) {
            char[] cArr = i;
            sb.append(cArr[(b >>> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        sb.append(')');
        return sb.toString();
    }

    public ByteString(byte[] bArr) {
        this.f = bArr;
    }
}
