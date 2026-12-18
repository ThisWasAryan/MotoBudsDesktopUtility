package androidx.compose.material.ripple;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material/ripple/Ripple;", "Landroidx/compose/foundation/Indication;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class Ripple implements Indication {
    public final boolean a;
    public final float b;
    public final MutableState c;

    public Ripple(boolean z, float f, MutableState mutableState) {
        this.a = z;
        this.b = f;
        this.c = mutableState;
    }

    @Override // androidx.compose.foundation.Indication
    public final IndicationInstance a(InteractionSource interactionSource, Composer composer) {
        composer.e(988743187);
        RippleTheme rippleTheme = (RippleTheme) composer.w(RippleThemeKt.a);
        composer.e(-1524341038);
        MutableState mutableState = this.c;
        long jA = ((Color) mutableState.getF()).a != Color.g ? ((Color) mutableState.getF()).a : rippleTheme.a(composer);
        composer.G();
        RippleIndicationInstance rippleIndicationInstanceB = b(interactionSource, this.a, this.b, SnapshotStateKt.j(new Color(jA), composer), SnapshotStateKt.j(rippleTheme.b(composer), composer), composer);
        EffectsKt.d(rippleIndicationInstanceB, interactionSource, new Ripple$rememberUpdatedInstance$1(interactionSource, rippleIndicationInstanceB, null), composer);
        composer.G();
        return rippleIndicationInstanceB;
    }

    public abstract RippleIndicationInstance b(InteractionSource interactionSource, boolean z, float f, MutableState mutableState, MutableState mutableState2, Composer composer);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ripple)) {
            return false;
        }
        Ripple ripple = (Ripple) obj;
        return this.a == ripple.a && Dp.a(this.b, ripple.b) && this.c.equals(ripple.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + e3.b(this.b, Boolean.hashCode(this.a) * 31, 31);
    }
}
