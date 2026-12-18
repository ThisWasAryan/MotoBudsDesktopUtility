package androidx.compose.foundation.text2.input.internal;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldCoreModifierKt {
    public static final InfiniteRepeatableSpec a = AnimationSpecKt.a(AnimationSpecKt.b(TextFieldCoreModifierKt$cursorAnimationSpec$1.g), 0, 6);
    public static final float b = 2.0f;

    public static final Rect a(Density density, int i, TextLayoutResult textLayoutResult, boolean z, int i2) {
        Rect rectC = textLayoutResult != null ? textLayoutResult.c(RangesKt.d(i, new IntRange(0, textLayoutResult.a.a.f.length(), 1))) : Rect.e;
        float f = rectC.a;
        int iB1 = density.b1(b);
        return Rect.a(rectC, z ? (i2 - f) - iB1 : f, z ? i2 - f : iB1 + f, 0.0f, 10);
    }
}
