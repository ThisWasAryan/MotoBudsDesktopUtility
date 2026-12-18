package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.yb;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: okio.SegmentedByteString, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/SegmentedByteString;", "Lokio/ByteString;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class C0172SegmentedByteString extends ByteString {
    public final transient byte[][] j;
    public final transient int[] k;

    public C0172SegmentedByteString(byte[][] bArr, int[] iArr) {
        super(ByteString.i.f);
        this.j = bArr;
        this.k = iArr;
    }

    @Override // okio.ByteString
    public final String a() {
        throw null;
    }

    @Override // okio.ByteString
    public final ByteString c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.j;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.k;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new ByteString(bArrDigest);
    }

    @Override // okio.ByteString
    public final int d() {
        return this.k[this.j.length - 1];
    }

    @Override // okio.ByteString
    public final String e() {
        return w().e();
    }

    @Override // okio.ByteString
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.d() == d() && o(0, byteString, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.ByteString
    public final int h(int i, byte[] bArr) {
        bArr.getClass();
        return w().h(i, bArr);
    }

    @Override // okio.ByteString
    public final int hashCode() {
        int i = this.g;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.j;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.k;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.g = i3;
        return i3;
    }

    @Override // okio.ByteString
    /* JADX INFO: renamed from: j */
    public final byte[] getF() {
        return t();
    }

    @Override // okio.ByteString
    public final byte k(int i) {
        byte[][] bArr = this.j;
        int length = bArr.length - 1;
        int[] iArr = this.k;
        SegmentedByteString.b(iArr[length], i, 1L);
        int iA = okio.internal.SegmentedByteString.a(this, i);
        return bArr[iA][(i - (iA == 0 ? 0 : iArr[iA - 1])) + iArr[bArr.length + iA]];
    }

    @Override // okio.ByteString
    public final int l(int i, byte[] bArr) {
        bArr.getClass();
        return w().l(i, bArr);
    }

    @Override // okio.ByteString
    public final boolean n(int i, int i2, int i3, byte[] bArr) {
        bArr.getClass();
        if (i < 0 || i > d() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iA = okio.internal.SegmentedByteString.a(this, i);
        while (i < i4) {
            int[] iArr = this.k;
            int i5 = iA == 0 ? 0 : iArr[iA - 1];
            int i6 = iArr[iA] - i5;
            byte[][] bArr2 = this.j;
            int i7 = iArr[bArr2.length + iA];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!SegmentedByteString.a((i - i5) + i7, i2, iMin, bArr2[iA], bArr)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iA++;
        }
        return true;
    }

    @Override // okio.ByteString
    public final boolean o(int i, ByteString byteString, int i2) {
        byteString.getClass();
        if (i >= 0 && i <= d() - i2) {
            int i3 = i2 + i;
            int iA = okio.internal.SegmentedByteString.a(this, i);
            int i4 = 0;
            while (i < i3) {
                int[] iArr = this.k;
                int i5 = iA == 0 ? 0 : iArr[iA - 1];
                int i6 = iArr[iA] - i5;
                byte[][] bArr = this.j;
                int i7 = iArr[bArr.length + iA];
                int iMin = Math.min(i3, i6 + i5) - i;
                if (byteString.n(i4, (i - i5) + i7, iMin, bArr[iA])) {
                    i4 += iMin;
                    i += iMin;
                    iA++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // okio.ByteString
    public final String p(Charset charset) {
        charset.getClass();
        return w().p(charset);
    }

    @Override // okio.ByteString
    public final ByteString q(int i, int i2) {
        if (i < 0) {
            j.v(e3.j("beginIndex=", i, " < 0"));
            return null;
        }
        if (i2 > d()) {
            yb.p(e3.p("endIndex=", i2, " > length("), d(), 41);
            return null;
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            j.v(e3.e(i2, i, "endIndex=", " < beginIndex="));
            return null;
        }
        if (i == 0 && i2 == d()) {
            return this;
        }
        if (i == i2) {
            return ByteString.i;
        }
        int iA = okio.internal.SegmentedByteString.a(this, i);
        int iA2 = okio.internal.SegmentedByteString.a(this, i2 - 1);
        byte[][] bArr = this.j;
        byte[][] bArr2 = (byte[][]) ArraysKt.s(iA, iA2 + 1, bArr);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.k;
        if (iA <= iA2) {
            int i4 = iA;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(iArr2[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr2.length] = iArr2[bArr.length + i4];
                if (i4 == iA2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iA != 0 ? iArr2[iA - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i7) + iArr[length];
        return new C0172SegmentedByteString(bArr2, iArr);
    }

    @Override // okio.ByteString
    public final ByteString s() {
        return w().s();
    }

    @Override // okio.ByteString
    public final byte[] t() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.j;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.k;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            ArraysKt.k(i3, i4, i4 + i6, bArr2[i], bArr);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // okio.ByteString
    public final String toString() {
        return w().toString();
    }

    @Override // okio.ByteString
    public final void v(Buffer buffer, int i) {
        int iA = okio.internal.SegmentedByteString.a(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.k;
            int i3 = iA == 0 ? 0 : iArr[iA - 1];
            int i4 = iArr[iA] - i3;
            byte[][] bArr = this.j;
            int i5 = iArr[bArr.length + iA];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            Segment segment = new Segment(bArr[iA], i6, i6 + iMin, true, false);
            Segment segment2 = buffer.f;
            if (segment2 == null) {
                segment.g = segment;
                segment.f = segment;
                buffer.f = segment;
            } else {
                Segment segment3 = segment2.g;
                segment3.getClass();
                segment3.b(segment);
            }
            i2 += iMin;
            iA++;
        }
        buffer.g += (long) i;
    }

    public final ByteString w() {
        return new ByteString(t());
    }
}
