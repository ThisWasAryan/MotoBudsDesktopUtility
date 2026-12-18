package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class FloatKeyframeAnimation extends KeyframeAnimation<Float> {
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object g(Keyframe keyframe, float f) {
        return Float.valueOf(m(keyframe, f));
    }

    public final float l() {
        return m(b(), d());
    }

    public final float m(Keyframe keyframe, float f) {
        float f2;
        Object obj = keyframe.b;
        Object obj2 = keyframe.b;
        if (obj == null || keyframe.c == null) {
            j.m("Missing values for keyframe.");
            return 0.0f;
        }
        LottieValueCallback lottieValueCallback = this.e;
        if (lottieValueCallback != null) {
            f2 = f;
            Float f3 = (Float) lottieValueCallback.b(keyframe.g, keyframe.h.floatValue(), (Float) obj2, (Float) keyframe.c, f2, e(), this.d);
            if (f3 != null) {
                return f3.floatValue();
            }
        } else {
            f2 = f;
        }
        if (keyframe.i == -3987645.8f) {
            keyframe.i = ((Float) obj2).floatValue();
        }
        float f4 = keyframe.i;
        if (keyframe.j == -3987645.8f) {
            keyframe.j = ((Float) keyframe.c).floatValue();
        }
        return MiscUtils.d(f4, keyframe.j, f2);
    }
}
