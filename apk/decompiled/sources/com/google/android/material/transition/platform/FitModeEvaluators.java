package com.google.android.material.transition.platform;

import android.graphics.RectF;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class FitModeEvaluators {
    public static final AnonymousClass1 a = new AnonymousClass1();
    public static final AnonymousClass2 b = new AnonymousClass2();

    /* JADX INFO: renamed from: com.google.android.material.transition.platform.FitModeEvaluators$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements FitModeEvaluator {
        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public final FitModeResult a(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float fD = TransitionUtils.d(f4, f6, f2, f3, f, true);
            float f8 = fD / f4;
            float f9 = fD / f6;
            return new FitModeResult(f8, f9, fD, f5 * f8, fD, f7 * f9);
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public final boolean b(FitModeResult fitModeResult) {
            return fitModeResult.d > fitModeResult.f;
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public final void c(RectF rectF, float f, FitModeResult fitModeResult) {
            rectF.bottom -= Math.abs(fitModeResult.f - fitModeResult.d) * f;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transition.platform.FitModeEvaluators$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 implements FitModeEvaluator {
        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public final FitModeResult a(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float fD = TransitionUtils.d(f5, f7, f2, f3, f, true);
            float f8 = fD / f5;
            float f9 = fD / f7;
            return new FitModeResult(f8, f9, f4 * f8, fD, f6 * f9, fD);
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public final boolean b(FitModeResult fitModeResult) {
            return fitModeResult.c > fitModeResult.e;
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public final void c(RectF rectF, float f, FitModeResult fitModeResult) {
            float fAbs = (Math.abs(fitModeResult.e - fitModeResult.c) / 2.0f) * f;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        }
    }
}
