package androidx.compose.material3;

import android.content.res.Configuration;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Landroidx/compose/animation/AnimatedVisibilityScope;", "invoke", "(Landroidx/compose/animation/AnimatedVisibilityScope;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class SearchBar_androidKt$DockedSearchBar$2$1$1 extends Lambda implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        Composer composer = (Composer) obj2;
        ((Number) obj3).intValue();
        float f = ((Configuration) composer.w(AndroidCompositionLocals_androidKt.a)).screenHeightDp;
        composer.e(747855826);
        boolean zG = composer.g(f);
        Object objF = composer.f();
        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
        if (zG || objF == composer$Companion$Empty$1) {
            objF = new Dp(f * 0.6666667f);
            composer.C(objF);
        }
        float f2 = ((Dp) objF).f;
        composer.G();
        composer.e(747855974);
        boolean zG2 = composer.g(f2);
        Object objF2 = composer.f();
        if (zG2 || objF2 == composer$Companion$Empty$1) {
            int i = SearchBar_androidKt.a;
            Dp dp = new Dp(240.0f);
            Dp dp2 = new Dp(f2);
            if (dp.compareTo(dp2) > 0) {
                dp = dp2;
            }
            objF2 = new Dp(dp.f);
            composer.C(objF2);
        }
        float f3 = ((Dp) objF2).f;
        composer.G();
        SizeKt.d(Modifier.Companion.f, f3, f2);
        throw null;
    }
}
