package com.google.android.material.transition.platform;

import android.graphics.RectF;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
interface FitModeEvaluator {
    FitModeResult a(float f, float f2, float f3, float f4, float f5, float f6, float f7);

    boolean b(FitModeResult fitModeResult);

    void c(RectF rectF, float f, FitModeResult fitModeResult);
}
