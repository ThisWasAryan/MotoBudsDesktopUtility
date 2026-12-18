package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class IntegerKeyframeAnimation extends KeyframeAnimation<Integer> {
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object g(Keyframe keyframe, float f) {
        return Integer.valueOf(l(keyframe, f));
    }

    public final int l(Keyframe keyframe, float f) {
        float f2;
        Object obj = keyframe.b;
        if (obj == null || keyframe.c == null) {
            j.m("Missing values for keyframe.");
            return 0;
        }
        LottieValueCallback lottieValueCallback = this.e;
        if (lottieValueCallback != null) {
            f2 = f;
            Integer num = (Integer) lottieValueCallback.b(keyframe.g, keyframe.h.floatValue(), (Integer) obj, (Integer) keyframe.c, f2, e(), this.d);
            if (num != null) {
                return num.intValue();
            }
        } else {
            f2 = f;
        }
        if (keyframe.k == 784923401) {
            keyframe.k = ((Integer) obj).intValue();
        }
        int i = keyframe.k;
        if (keyframe.l == 784923401) {
            keyframe.l = ((Integer) keyframe.c).intValue();
        }
        int i2 = keyframe.l;
        PointF pointF = MiscUtils.a;
        return (int) (((i2 - i) * f2) + i);
    }
}
