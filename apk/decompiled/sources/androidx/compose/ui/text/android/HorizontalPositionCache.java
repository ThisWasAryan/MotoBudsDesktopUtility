package androidx.compose.ui.text.android;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/android/HorizontalPositionCache;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class HorizontalPositionCache {
    public final TextLayout a;
    public int b = -1;
    public float c;

    public HorizontalPositionCache(TextLayout textLayout) {
        this.a = textLayout;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public final float a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i2 = 1;
        TextLayout textLayout = this.a;
        if (z) {
            int iA = LayoutCompatKt.a(textLayout.c, i, z);
            int lineStart = textLayout.c.getLineStart(iA);
            int iF = textLayout.f(iA);
            if (i == lineStart || i == iF) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i3 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.b == i4) {
            return this.c;
        }
        float fH = z3 ? textLayout.h(i, z) : textLayout.i(i, z);
        if (z2) {
            this.b = i4;
            this.c = fH;
        }
        return fH;
    }
}
