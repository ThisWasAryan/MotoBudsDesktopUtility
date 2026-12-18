package androidx.compose.material.ripple;

import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material-ripple_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RippleKt {
    public static final TweenSpec a = new TweenSpec(15, EasingKt.c, 2);

    public static final PlatformRipple a(boolean z, float f, long j, Composer composer, int i, int i2) {
        composer.e(1635163520);
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            f = Float.NaN;
        }
        if ((i2 & 4) != 0) {
            j = Color.g;
        }
        MutableState mutableStateJ = SnapshotStateKt.j(new Color(j), composer);
        Boolean boolValueOf = Boolean.valueOf(z);
        Dp dp = new Dp(f);
        composer.e(511388516);
        boolean zI = composer.I(boolValueOf) | composer.I(dp);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            objF = new PlatformRipple(z, f, mutableStateJ);
            composer.C(objF);
        }
        composer.G();
        PlatformRipple platformRipple = (PlatformRipple) objF;
        composer.G();
        return platformRipple;
    }
}
