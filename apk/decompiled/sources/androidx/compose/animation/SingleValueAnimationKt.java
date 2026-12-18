package androidx.compose.animation;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"animation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SingleValueAnimationKt {
    public static final State a(long j, FiniteAnimationSpec finiteAnimationSpec, Composer composer, int i) {
        composer.e(-451899108);
        ColorSpace colorSpaceF = Color.f(j);
        composer.e(1157296644);
        boolean zI = composer.I(colorSpaceF);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            Function1 function1 = ColorVectorConverterKt.a;
            objF = (TwoWayConverter) ColorVectorConverterKt$ColorToVector$1.g.i(Color.f(j));
            composer.C(objF);
        }
        composer.G();
        State stateC = AnimateAsStateKt.c(new Color(j), (TwoWayConverter) objF, finiteAnimationSpec, null, "ColorAnimation", composer, 576, 8);
        composer.G();
        return stateC;
    }
}
