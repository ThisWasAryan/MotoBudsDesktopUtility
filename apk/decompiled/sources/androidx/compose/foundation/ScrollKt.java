package androidx.compose.foundation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ScrollKt {
    public static Modifier a(Modifier modifier, ScrollState scrollState) {
        return ComposedModifierKt.a(modifier, InspectableValueKt.a(), new ScrollKt$scroll$2(scrollState, false));
    }

    public static final ScrollState b(Composer composer) {
        composer.e(-1464256199);
        Object[] objArr = new Object[0];
        SaverKt$Saver$1 saverKt$Saver$1 = ScrollState.i;
        composer.e(546516376);
        boolean zH = composer.h(0);
        Object objF = composer.f();
        if (zH || objF == Composer.Companion.a) {
            objF = new ScrollKt$rememberScrollState$1$1(0);
            composer.C(objF);
        }
        composer.G();
        ScrollState scrollState = (ScrollState) RememberSaveableKt.b(objArr, saverKt$Saver$1, (Function0) objF, composer, 4);
        composer.G();
        return scrollState;
    }

    public static Modifier c(Modifier modifier, ScrollState scrollState) {
        return ComposedModifierKt.a(modifier, InspectableValueKt.a(), new ScrollKt$scroll$2(scrollState, true));
    }
}
