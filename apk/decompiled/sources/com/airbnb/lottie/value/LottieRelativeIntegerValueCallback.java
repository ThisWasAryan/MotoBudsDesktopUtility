package com.airbnb.lottie.value;

import android.graphics.PointF;
import com.airbnb.lottie.utils.MiscUtils;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LottieRelativeIntegerValueCallback extends LottieValueCallback<Integer> {
    @Override // com.airbnb.lottie.value.LottieValueCallback
    public final Object a(LottieFrameInfo lottieFrameInfo) {
        int iIntValue = ((Integer) lottieFrameInfo.c).intValue();
        int iIntValue2 = ((Integer) lottieFrameInfo.d).intValue();
        float f = lottieFrameInfo.f;
        PointF pointF = MiscUtils.a;
        int i = (int) ((f * (iIntValue2 - iIntValue)) + iIntValue);
        Object obj = this.b;
        if (obj != null) {
            return Integer.valueOf(((Integer) obj).intValue() + i);
        }
        j.x("You must provide a static value in the constructor , call setValue, or override getValue.");
        return null;
    }
}
