package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation<PointF, PointF> {
    public final PointF i;
    public final PointF j;
    public final FloatKeyframeAnimation k;
    public final FloatKeyframeAnimation l;
    public LottieValueCallback m;
    public LottieValueCallback n;

    public SplitDimensionPathKeyframeAnimation(FloatKeyframeAnimation floatKeyframeAnimation, FloatKeyframeAnimation floatKeyframeAnimation2) {
        super(Collections.EMPTY_LIST);
        this.i = new PointF();
        this.j = new PointF();
        this.k = floatKeyframeAnimation;
        this.l = floatKeyframeAnimation2;
        j(this.d);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object f() {
        return l(0.0f);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final /* bridge */ /* synthetic */ Object g(Keyframe keyframe, float f) {
        return l(f);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final void j(float f) {
        FloatKeyframeAnimation floatKeyframeAnimation = this.k;
        floatKeyframeAnimation.j(f);
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.l;
        floatKeyframeAnimation2.j(f);
        this.i.set(((Float) floatKeyframeAnimation.f()).floatValue(), ((Float) floatKeyframeAnimation2.f()).floatValue());
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            ((BaseKeyframeAnimation.AnimationListener) arrayList.get(i)).a();
            i++;
        }
    }

    public final PointF l(float f) {
        float f2;
        Float f3;
        FloatKeyframeAnimation floatKeyframeAnimation;
        Keyframe keyframeB;
        FloatKeyframeAnimation floatKeyframeAnimation2;
        Keyframe keyframeB2;
        Float f4 = null;
        if (this.m == null || (keyframeB2 = (floatKeyframeAnimation2 = this.k).b()) == null) {
            f2 = f;
            f3 = null;
        } else {
            float fD = floatKeyframeAnimation2.d();
            Float f5 = keyframeB2.h;
            LottieValueCallback lottieValueCallback = this.m;
            float f6 = keyframeB2.g;
            f2 = f;
            f3 = (Float) lottieValueCallback.b(f6, f5 == null ? f6 : f5.floatValue(), (Float) keyframeB2.b, (Float) keyframeB2.c, f, f, fD);
        }
        if (this.n != null && (keyframeB = (floatKeyframeAnimation = this.l).b()) != null) {
            float fD2 = floatKeyframeAnimation.d();
            Float f7 = keyframeB.h;
            LottieValueCallback lottieValueCallback2 = this.n;
            float f8 = keyframeB.g;
            f4 = (Float) lottieValueCallback2.b(f8, f7 == null ? f8 : f7.floatValue(), (Float) keyframeB.b, (Float) keyframeB.c, f2, f2, fD2);
        }
        PointF pointF = this.i;
        PointF pointF2 = this.j;
        if (f3 == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f3.floatValue(), 0.0f);
        }
        if (f4 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f4.floatValue());
        return pointF2;
    }
}
