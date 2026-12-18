package com.google.android.material.transition.platform;

import androidx.annotation.RequiresApi;
import defpackage.e3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class FadeModeEvaluators {
    public static final AnonymousClass1 a = new AnonymousClass1();
    public static final AnonymousClass2 b = new AnonymousClass2();

    /* JADX INFO: renamed from: com.google.android.material.transition.platform.FadeModeEvaluators$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements FadeModeEvaluator {
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        public final FadeModeResult a(float f, float f2, float f3) {
            return new FadeModeResult(255, TransitionUtils.e(f2, f3, f, 0, 255), true);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transition.platform.FadeModeEvaluators$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 implements FadeModeEvaluator {
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        public final FadeModeResult a(float f, float f2, float f3) {
            return new FadeModeResult(TransitionUtils.e(f2, f3, f, 255, 0), 255, false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transition.platform.FadeModeEvaluators$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass3 implements FadeModeEvaluator {
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        public final FadeModeResult a(float f, float f2, float f3) {
            return new FadeModeResult(TransitionUtils.e(f2, f3, f, 255, 0), TransitionUtils.e(f2, f3, f, 0, 255), false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transition.platform.FadeModeEvaluators$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass4 implements FadeModeEvaluator {
        @Override // com.google.android.material.transition.platform.FadeModeEvaluator
        public final FadeModeResult a(float f, float f2, float f3) {
            float fA = e3.a(f3, f2, 0.35f, f2);
            return new FadeModeResult(TransitionUtils.e(f2, fA, f, 255, 0), TransitionUtils.e(fA, f3, f, 0, 255), false);
        }
    }
}
