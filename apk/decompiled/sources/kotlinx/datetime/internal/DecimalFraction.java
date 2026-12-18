package kotlinx.datetime.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/internal/DecimalFraction;", "", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DecimalFraction implements Comparable<DecimalFraction> {
    public final int f;
    public final int g;

    public DecimalFraction(int i, int i2) {
        this.f = i;
        this.g = i2;
        if (i2 >= 0) {
            return;
        }
        j.v(wa.e(i2, "Digits must be non-negative, but was "));
        throw null;
    }

    public final int a(int i) {
        int i2 = this.f;
        int i3 = this.g;
        if (i == i3) {
            return i2;
        }
        int[] iArr = MathKt.a;
        return i > i3 ? i2 * iArr[i - i3] : i2 / iArr[i3 - i];
    }

    @Override // java.lang.Comparable
    public final int compareTo(DecimalFraction decimalFraction) {
        DecimalFraction decimalFraction2 = decimalFraction;
        decimalFraction2.getClass();
        int iMax = Math.max(this.g, decimalFraction2.g);
        return Intrinsics.b(a(iMax), decimalFraction2.a(iMax));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DecimalFraction)) {
            return false;
        }
        DecimalFraction decimalFraction = (DecimalFraction) obj;
        int iMax = Math.max(this.g, decimalFraction.g);
        return Intrinsics.b(a(iMax), decimalFraction.a(iMax)) == 0;
    }

    public final int hashCode() {
        throw new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = MathKt.a[this.g];
        int i2 = this.f;
        sb.append(i2 / i);
        sb.append('.');
        sb.append(StringsKt.I(String.valueOf((i2 % i) + i), "1"));
        return sb.toString();
    }
}
