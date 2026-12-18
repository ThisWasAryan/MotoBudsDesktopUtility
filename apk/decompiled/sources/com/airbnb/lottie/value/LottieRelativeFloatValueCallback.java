package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LottieRelativeFloatValueCallback extends LottieValueCallback<Float> {
    @Override // com.airbnb.lottie.value.LottieValueCallback
    public final Object a(LottieFrameInfo lottieFrameInfo) {
        float fD = MiscUtils.d(((Float) lottieFrameInfo.c).floatValue(), ((Float) lottieFrameInfo.d).floatValue(), lottieFrameInfo.f);
        Object obj = this.b;
        if (obj != null) {
            return Float.valueOf(((Float) obj).floatValue() + fD);
        }
        j.x("You must provide a static value in the constructor , call setValue, or override getValue.");
        return null;
    }
}
