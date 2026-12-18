package androidx.compose.animation.core;

import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingFunctionsKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.m5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class EasingKt {
    public static final CubicBezierEasing a = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);
    public static final CubicBezierEasing b = new CubicBezierEasing(0.0f, 0.0f, 0.2f, 1.0f);
    public static final m5 c;

    /* JADX WARN: Type inference failed for: r0v3, types: [m5] */
    static {
        new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);
        c = new Easing() { // from class: m5
            public final /* synthetic */ int a = 1;

            @Override // androidx.compose.animation.core.Easing
            public final float a(float f) {
                float f2;
                float f3;
                switch (this.a) {
                    case 0:
                        int i = EasingFunctionsKt.a;
                        if (f < 0.36363637f) {
                            return 7.5625f * f * f;
                        }
                        if (f < 0.72727275f) {
                            float f4 = f - 0.54545456f;
                            f2 = 7.5625f * f4 * f4;
                            f3 = 0.75f;
                        } else if (f < 0.90909094f) {
                            float f5 = f - 0.8181818f;
                            f2 = 7.5625f * f5 * f5;
                            f3 = 0.9375f;
                        } else {
                            float f6 = f - 0.95454544f;
                            f2 = 7.5625f * f6 * f6;
                            f3 = 0.984375f;
                        }
                        return f2 + f3;
                    default:
                        CubicBezierEasing cubicBezierEasing = EasingKt.a;
                        return f;
                }
            }
        };
    }
}
