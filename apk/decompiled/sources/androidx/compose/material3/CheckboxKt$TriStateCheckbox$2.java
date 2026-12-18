package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.material3.tokens.CheckboxTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.state.ToggleableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class CheckboxKt$TriStateCheckbox$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ ToggleableState g;
    public final /* synthetic */ Function0 h;
    public final /* synthetic */ Modifier i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ CheckboxColors k;
    public final /* synthetic */ MutableInteractionSource l;
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckboxKt$TriStateCheckbox$2(ToggleableState toggleableState, Function0 function0, Modifier modifier, boolean z, CheckboxColors checkboxColors, MutableInteractionSource mutableInteractionSource, int i) {
        super(2);
        this.g = toggleableState;
        this.h = function0;
        this.i = modifier;
        this.j = z;
        this.k = checkboxColors;
        this.l = mutableInteractionSource;
        this.m = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        CheckboxColors checkboxColors;
        Function0 function0;
        MutableInteractionSource mutableInteractionSource;
        Modifier modifierA;
        ToggleableState toggleableState;
        CheckboxColors checkboxColors2;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.m | 1);
        ComposerImpl composerImplO = ((Composer) obj).o(-1608358065);
        int i2 = iA & 6;
        ToggleableState toggleableState2 = this.g;
        if (i2 == 0) {
            i = (composerImplO.I(toggleableState2) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        Function0 function1 = this.h;
        if (i3 == 0) {
            i |= composerImplO.k(function1) ? 32 : 16;
        }
        int i4 = iA & 384;
        Modifier modifier = this.i;
        if (i4 == 0) {
            i |= composerImplO.I(modifier) ? 256 : 128;
        }
        int i5 = iA & 3072;
        boolean z = this.j;
        if (i5 == 0) {
            i |= composerImplO.c(z) ? 2048 : 1024;
        }
        int i6 = iA & 24576;
        CheckboxColors checkboxColors3 = this.k;
        if (i6 == 0) {
            i |= composerImplO.I(checkboxColors3) ? 16384 : 8192;
        }
        int i7 = 196608 & iA;
        MutableInteractionSource mutableInteractionSource2 = this.l;
        if (i7 == 0) {
            i |= composerImplO.I(mutableInteractionSource2) ? 131072 : 65536;
        }
        if ((74899 & i) == 74898 && composerImplO.r()) {
            composerImplO.v();
            checkboxColors2 = checkboxColors3;
            toggleableState = toggleableState2;
            function0 = function1;
            mutableInteractionSource = mutableInteractionSource2;
            modifier = modifier;
        } else {
            composerImplO.n0();
            if ((iA & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            composerImplO.e(1797978252);
            Modifier modifier2 = Modifier.Companion.f;
            if (function1 != null) {
                checkboxColors = checkboxColors3;
                function0 = function1;
                mutableInteractionSource = mutableInteractionSource2;
                modifierA = ToggleableKt.a(toggleableState2, mutableInteractionSource, RippleKt.a(false, CheckboxTokens.a / 2.0f, 0L, composerImplO, 54, 4), z, new Role(1), function0);
            } else {
                checkboxColors = checkboxColors3;
                function0 = function1;
                mutableInteractionSource = mutableInteractionSource2;
                modifierA = modifier2;
            }
            toggleableState = toggleableState2;
            composerImplO.T(false);
            if (function0 != null) {
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = InteractiveComponentSizeKt.a;
                modifier2 = MinimumInteractiveModifier.f;
            }
            checkboxColors2 = checkboxColors;
            CheckboxKt.a(z, toggleableState, PaddingKt.f(modifier.K(modifier2).K(modifierA), 2.0f), checkboxColors2, composerImplO, ((i >> 9) & 14) | ((i << 3) & 112) | ((i >> 3) & 7168));
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new CheckboxKt$TriStateCheckbox$2(toggleableState, function0, modifier, z, checkboxColors2, mutableInteractionSource, iA);
        }
        return Unit.a;
    }
}
