package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class LabelKt$HandleInteractions$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ BasicTooltipState h;
    public final /* synthetic */ MutableInteractionSource i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabelKt$HandleInteractions$2(boolean z, BasicTooltipState basicTooltipState, MutableInteractionSource mutableInteractionSource, int i) {
        super(2);
        this.g = z;
        this.h = basicTooltipState;
        this.i = mutableInteractionSource;
        this.j = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.j | 1);
        ComposerImpl composerImplO = ((Composer) obj).o(-1479255681);
        int i2 = iA & 6;
        boolean z = this.g;
        if (i2 == 0) {
            i = (composerImplO.c(z) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        BasicTooltipState basicTooltipState = this.h;
        if (i3 == 0) {
            i |= composerImplO.I(basicTooltipState) ? 32 : 16;
        }
        int i4 = iA & 384;
        MutableInteractionSource mutableInteractionSource = this.i;
        if (i4 == 0) {
            i |= composerImplO.I(mutableInteractionSource) ? 256 : 128;
        }
        if ((i & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
        } else if (z) {
            composerImplO.e(-404204353);
            boolean z2 = ((i & 112) == 32) | ((i & 896) == 256);
            Object objF = composerImplO.f();
            if (z2 || objF == Composer.Companion.a) {
                objF = new LabelKt$HandleInteractions$1$1(mutableInteractionSource, basicTooltipState, null);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            EffectsKt.c(composerImplO, mutableInteractionSource, (Function2) objF);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new LabelKt$HandleInteractions$2(z, basicTooltipState, mutableInteractionSource, iA);
        }
        return Unit.a;
    }
}
