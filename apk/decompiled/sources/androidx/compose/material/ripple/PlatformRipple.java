package androidx.compose.material.ripple;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import defpackage.h9;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material/ripple/PlatformRipple;", "Landroidx/compose/material/ripple/Ripple;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PlatformRipple extends Ripple {
    @Override // androidx.compose.material.ripple.Ripple
    public final RippleIndicationInstance b(InteractionSource interactionSource, boolean z, float f, MutableState mutableState, MutableState mutableState2, Composer composer) {
        composer.e(331259447);
        composer.e(-1737891121);
        Object objW = composer.w(AndroidCompositionLocals_androidKt.f);
        while (!(objW instanceof ViewGroup)) {
            Object parent = ((View) objW).getParent();
            if (!(parent instanceof View)) {
                h9.j(objW, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?", "Couldn't find a valid parent for ");
                return null;
            }
            objW = parent;
        }
        ViewGroup viewGroup = (ViewGroup) objW;
        composer.G();
        composer.e(1643267293);
        boolean zIsInEditMode = viewGroup.isInEditMode();
        Object obj = Composer.Companion.a;
        if (zIsInEditMode) {
            composer.e(511388516);
            boolean zI = composer.I(this) | composer.I(interactionSource);
            Object objF = composer.f();
            if (zI || objF == obj) {
                objF = new CommonRippleIndicationInstance(z, f, mutableState, mutableState2);
                composer.C(objF);
            }
            composer.G();
            CommonRippleIndicationInstance commonRippleIndicationInstance = (CommonRippleIndicationInstance) objF;
            composer.G();
            composer.G();
            return commonRippleIndicationInstance;
        }
        composer.G();
        composer.e(1618982084);
        boolean zI2 = composer.I(this) | composer.I(interactionSource) | composer.I(viewGroup);
        Object objF2 = composer.f();
        if (zI2 || objF2 == obj) {
            Object androidRippleIndicationInstance = new AndroidRippleIndicationInstance(z, f, mutableState, mutableState2, viewGroup);
            composer.C(androidRippleIndicationInstance);
            objF2 = androidRippleIndicationInstance;
        }
        composer.G();
        AndroidRippleIndicationInstance androidRippleIndicationInstance2 = (AndroidRippleIndicationInstance) objF2;
        composer.G();
        return androidRippleIndicationInstance2;
    }
}
