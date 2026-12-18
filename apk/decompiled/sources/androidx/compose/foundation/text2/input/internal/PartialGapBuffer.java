package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/PartialGapBuffer;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PartialGapBuffer implements CharSequence {
    public CharSequence f;
    public GapBuffer g;
    public int h = -1;
    public int i = -1;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/PartialGapBuffer$Companion;", "", "", "BUF_SIZE", "I", "NOWHERE", "SURROUNDING_SIZE", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public PartialGapBuffer(CharSequence charSequence) {
        this.f = charSequence;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        GapBuffer gapBuffer = this.g;
        if (gapBuffer == null) {
            return this.f.charAt(i);
        }
        if (i < this.h) {
            return this.f.charAt(i);
        }
        int iA = gapBuffer.a - gapBuffer.a();
        int i2 = this.h;
        if (i >= iA + i2) {
            return this.f.charAt(i - ((iA - this.i) + i2));
        }
        int i3 = i - i2;
        int i4 = gapBuffer.c;
        char[] cArr = gapBuffer.b;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + gapBuffer.d];
    }

    public final void d(int i, int i2, CharSequence charSequence, int i3, int i4) {
        if (i > i2) {
            j.v(e3.e(i, i2, "start=", " > end="));
            return;
        }
        if (i3 > i4) {
            j.v(e3.e(i3, i4, "textStart=", " > textEnd="));
            return;
        }
        if (i < 0) {
            j.v(wa.e(i, "start must be non-negative, but was "));
            return;
        }
        if (i3 < 0) {
            j.v(wa.e(i3, "textStart must be non-negative, but was "));
            return;
        }
        GapBuffer gapBuffer = this.g;
        int i5 = i4 - i3;
        if (gapBuffer == null) {
            int iMax = Math.max(255, i5 + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(this.f.length() - i2, 64);
            int i6 = i - iMin;
            ToCharArray_androidKt.a(this.f, cArr, 0, i6, i);
            int i7 = iMax - iMin2;
            int i8 = iMin2 + i2;
            ToCharArray_androidKt.a(this.f, cArr, i7, i2, i8);
            ToCharArray_androidKt.a(charSequence, cArr, iMin, i3, i4);
            GapBuffer gapBuffer2 = new GapBuffer();
            gapBuffer2.a = iMax;
            gapBuffer2.b = cArr;
            gapBuffer2.c = iMin + i5;
            gapBuffer2.d = i7;
            this.g = gapBuffer2;
            this.h = i6;
            this.i = i8;
            return;
        }
        int i9 = this.h;
        int i10 = i - i9;
        int i11 = i2 - i9;
        if (i10 < 0 || i11 > gapBuffer.a - gapBuffer.a()) {
            this.f = toString();
            this.g = null;
            this.h = -1;
            this.i = -1;
            d(i, i2, charSequence, i3, i4);
            return;
        }
        int i12 = i5 - (i11 - i10);
        if (i12 > gapBuffer.a()) {
            int iA = i12 - gapBuffer.a();
            int i13 = gapBuffer.a;
            do {
                i13 *= 2;
            } while (i13 - gapBuffer.a < iA);
            char[] cArr2 = new char[i13];
            ArraysKt.n(gapBuffer.b, cArr2, 0, 0, gapBuffer.c);
            int i14 = gapBuffer.a;
            int i15 = gapBuffer.d;
            int i16 = i14 - i15;
            int i17 = i13 - i16;
            ArraysKt.n(gapBuffer.b, cArr2, i17, i15, i16 + i15);
            gapBuffer.b = cArr2;
            gapBuffer.a = i13;
            gapBuffer.d = i17;
        }
        int i18 = gapBuffer.c;
        if (i10 < i18 && i11 <= i18) {
            int i19 = i18 - i11;
            char[] cArr3 = gapBuffer.b;
            ArraysKt.n(cArr3, cArr3, gapBuffer.d - i19, i11, i18);
            gapBuffer.c = i10;
            gapBuffer.d -= i19;
        } else if (i10 >= i18 || i11 < i18) {
            int iA2 = i10 + gapBuffer.a();
            int iA3 = i11 + gapBuffer.a();
            int i20 = gapBuffer.d;
            char[] cArr4 = gapBuffer.b;
            ArraysKt.n(cArr4, cArr4, gapBuffer.c, i20, iA2);
            gapBuffer.c += iA2 - i20;
            gapBuffer.d = iA3;
        } else {
            gapBuffer.d = i11 + gapBuffer.a();
            gapBuffer.c = i10;
        }
        ToCharArray_androidKt.a(charSequence, gapBuffer.b, gapBuffer.c, i3, i4);
        gapBuffer.c += i5;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        GapBuffer gapBuffer = this.g;
        CharSequence charSequence = this.f;
        if (gapBuffer == null) {
            return charSequence.length();
        }
        return (gapBuffer.a - gapBuffer.a()) + (charSequence.length() - (this.i - this.h));
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return toString().subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        GapBuffer gapBuffer = this.g;
        CharSequence charSequence = this.f;
        if (gapBuffer == null) {
            return charSequence.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, this.h);
        sb.append(gapBuffer.b, 0, gapBuffer.c);
        char[] cArr = gapBuffer.b;
        int i = gapBuffer.d;
        sb.append(cArr, i, gapBuffer.a - i);
        CharSequence charSequence2 = this.f;
        sb.append(charSequence2, this.i, charSequence2.length());
        return sb.toString();
    }
}
