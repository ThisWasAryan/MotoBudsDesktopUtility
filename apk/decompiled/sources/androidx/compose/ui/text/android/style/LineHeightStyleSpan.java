package androidx.compose.ui.text.android.style;

import android.graphics.Paint;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "Landroid/text/style/LineHeightSpan;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LineHeightStyleSpan implements android.text.style.LineHeightSpan {
    public final float f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final float j;
    public int k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;
    public int n = Integer.MIN_VALUE;
    public int o;
    public int p;

    public LineHeightStyleSpan(float f, int i, boolean z, boolean z2, float f2) {
        this.f = f;
        this.g = i;
        this.h = z;
        this.i = z2;
        this.j = f2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            j.m("topRatio should be in [0..1] range or -1");
            throw null;
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5 = fontMetricsInt.descent;
        int i6 = fontMetricsInt.ascent;
        if (i5 - i6 <= 0) {
            return;
        }
        boolean z = i == 0;
        boolean z2 = i2 == this.g;
        boolean z3 = this.i;
        boolean z4 = this.h;
        if (z && z2 && z4 && z3) {
            return;
        }
        if (this.k == Integer.MIN_VALUE) {
            int i7 = i5 - i6;
            int iCeil = (int) Math.ceil(this.f);
            int i8 = iCeil - i7;
            float fAbs = this.j;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int iCeil2 = (int) (i8 <= 0 ? Math.ceil(i8 * fAbs) : Math.ceil((1.0f - fAbs) * i8));
            int i9 = fontMetricsInt.descent;
            int i10 = iCeil2 + i9;
            this.m = i10;
            int i11 = i10 - iCeil;
            this.l = i11;
            if (z4) {
                i11 = fontMetricsInt.ascent;
            }
            this.k = i11;
            if (z3) {
                i10 = i9;
            }
            this.n = i10;
            this.o = fontMetricsInt.ascent - i11;
            this.p = i10 - i9;
        }
        fontMetricsInt.ascent = z ? this.k : this.l;
        fontMetricsInt.descent = z2 ? this.n : this.m;
    }
}
