package androidx.compose.ui.text.android;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.android.style.LetterSpacingSpanEm;
import androidx.compose.ui.text.android.style.LetterSpacingSpanPx;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/android/LayoutIntrinsics;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class LayoutIntrinsics {
    public final CharSequence a;
    public final TextPaint b;
    public final int c;
    public float d = Float.NaN;
    public float e = Float.NaN;
    public BoringLayout.Metrics f;
    public boolean g;

    public LayoutIntrinsics(CharSequence charSequence, TextPaint textPaint, int i) {
        this.a = charSequence;
        this.b = textPaint;
        this.c = i;
    }

    public final BoringLayout.Metrics a() {
        if (!this.g) {
            TextDirectionHeuristic textDirectionHeuristicA = TextLayoutKt.a(this.c);
            int i = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.a;
            TextPaint textPaint = this.b;
            this.f = i >= 33 ? BoringLayoutFactory33.b(charSequence, textPaint, textDirectionHeuristicA) : BoringLayoutFactoryDefault.b(charSequence, textPaint, textDirectionHeuristicA);
            this.g = true;
        }
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    public final float b() {
        if (!Float.isNaN(this.d)) {
            return this.d;
        }
        BoringLayout.Metrics metricsA = a();
        Float fValueOf = metricsA != null ? Float.valueOf(metricsA.width) : null;
        TextPaint textPaint = this.b;
        CharSequence charSequence = this.a;
        if (fValueOf == null) {
            fValueOf = Float.valueOf((float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint)));
        }
        if (fValueOf.floatValue() != 0.0f) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (spanned.nextSpanTransition(-1, spanned.length(), LetterSpacingSpanPx.class) != spanned.length() || spanned.nextSpanTransition(-1, spanned.length(), LetterSpacingSpanEm.class) != spanned.length()) {
                    fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
            }
        }
        float fFloatValue = fValueOf.floatValue();
        this.d = fFloatValue;
        return fFloatValue;
    }
}
