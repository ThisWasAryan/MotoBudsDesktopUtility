package androidx.compose.foundation.interaction;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FocusInteractionKt {
    public static final MutableState a(InteractionSource interactionSource, Composer composer, int i) {
        composer.e(-1805515472);
        composer.e(-492369756);
        Object objF = composer.f();
        Object obj = Composer.Companion.a;
        if (objF == obj) {
            objF = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
            composer.C(objF);
        }
        composer.G();
        MutableState mutableState = (MutableState) objF;
        composer.e(-1414746436);
        boolean zI = composer.I(interactionSource) | composer.I(mutableState);
        Object objF2 = composer.f();
        if (zI || objF2 == obj) {
            objF2 = new FocusInteractionKt$collectIsFocusedAsState$1$1(interactionSource, mutableState, null);
            composer.C(objF2);
        }
        composer.G();
        EffectsKt.c(composer, interactionSource, (Function2) objF2);
        composer.G();
        return mutableState;
    }
}
