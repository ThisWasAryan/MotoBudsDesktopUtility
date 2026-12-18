package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002¨\u0006\u0002²\u0006\f\u0010\u0001\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "focused", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldDefaultsKt {
    public static final MutableState a(boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, float f, float f2, Composer composer, int i) {
        State stateJ;
        State stateJ2;
        composer.e(-1633063017);
        MutableState mutableStateA = FocusInteractionKt.a(interactionSource, composer, (i >> 6) & 14);
        textFieldColors.getClass();
        composer.e(-1877482635);
        MutableState mutableStateA2 = FocusInteractionKt.a(interactionSource, composer, ((i & 8190) >> 6) & 14);
        if (z && !z2) {
            ((Boolean) mutableStateA2.getF()).booleanValue();
        }
        if (z) {
            composer.e(715804770);
            stateJ = SingleValueAnimationKt.a(0L, AnimationSpecKt.d(150, 0, null, 6), composer, 48);
            composer.G();
        } else {
            composer.e(715804875);
            stateJ = SnapshotStateKt.j(new Color(0L), composer);
            composer.G();
        }
        composer.G();
        if (!((Boolean) mutableStateA.getF()).booleanValue()) {
            f = f2;
        }
        if (z) {
            composer.e(-1927721478);
            stateJ2 = AnimateAsStateKt.a(f, AnimationSpecKt.d(150, 0, null, 6), composer, 48, 12);
            composer.G();
        } else {
            composer.e(-1927721380);
            stateJ2 = SnapshotStateKt.j(new Dp(f2), composer);
            composer.G();
        }
        MutableState mutableStateJ = SnapshotStateKt.j(new BorderStroke(((Dp) stateJ2.getF()).f, new SolidColor(((Color) stateJ.getF()).a)), composer);
        composer.G();
        return mutableStateJ;
    }
}
