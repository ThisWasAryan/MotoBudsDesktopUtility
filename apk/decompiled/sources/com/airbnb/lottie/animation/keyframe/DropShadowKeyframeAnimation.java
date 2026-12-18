package com.airbnb.lottie.animation.keyframe;

import android.graphics.Color;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.parser.DropShadowEffect;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class DropShadowKeyframeAnimation implements BaseKeyframeAnimation.AnimationListener {
    public final BaseKeyframeAnimation.AnimationListener a;
    public final ColorKeyframeAnimation b;
    public final FloatKeyframeAnimation c;
    public final FloatKeyframeAnimation d;
    public final FloatKeyframeAnimation e;
    public final FloatKeyframeAnimation f;
    public boolean g = true;

    public DropShadowKeyframeAnimation(BaseKeyframeAnimation.AnimationListener animationListener, BaseLayer baseLayer, DropShadowEffect dropShadowEffect) {
        this.a = animationListener;
        BaseKeyframeAnimation baseKeyframeAnimationA = dropShadowEffect.a.a();
        this.b = (ColorKeyframeAnimation) baseKeyframeAnimationA;
        baseKeyframeAnimationA.a(this);
        baseLayer.g(baseKeyframeAnimationA);
        BaseKeyframeAnimation baseKeyframeAnimationA2 = dropShadowEffect.b.a();
        this.c = (FloatKeyframeAnimation) baseKeyframeAnimationA2;
        baseKeyframeAnimationA2.a(this);
        baseLayer.g(baseKeyframeAnimationA2);
        BaseKeyframeAnimation baseKeyframeAnimationA3 = dropShadowEffect.c.a();
        this.d = (FloatKeyframeAnimation) baseKeyframeAnimationA3;
        baseKeyframeAnimationA3.a(this);
        baseLayer.g(baseKeyframeAnimationA3);
        BaseKeyframeAnimation baseKeyframeAnimationA4 = dropShadowEffect.d.a();
        this.e = (FloatKeyframeAnimation) baseKeyframeAnimationA4;
        baseKeyframeAnimationA4.a(this);
        baseLayer.g(baseKeyframeAnimationA4);
        BaseKeyframeAnimation baseKeyframeAnimationA5 = dropShadowEffect.e.a();
        this.f = (FloatKeyframeAnimation) baseKeyframeAnimationA5;
        baseKeyframeAnimationA5.a(this);
        baseLayer.g(baseKeyframeAnimationA5);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void a() {
        this.g = true;
        this.a.a();
    }

    public final void b(LPaint lPaint) {
        if (this.g) {
            this.g = false;
            double dFloatValue = ((double) ((Float) this.d.f()).floatValue()) * 0.017453292519943295d;
            float fFloatValue = ((Float) this.e.f()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.b.f()).intValue();
            lPaint.setShadowLayer(((Float) this.f.f()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.c.f()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    public final void c(final LottieValueCallback lottieValueCallback) {
        this.c.k(new LottieValueCallback<Float>() { // from class: com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation.1
            @Override // com.airbnb.lottie.value.LottieValueCallback
            public final Object a(LottieFrameInfo lottieFrameInfo) {
                Float f = (Float) lottieValueCallback.b;
                if (f == null) {
                    return null;
                }
                return Float.valueOf(f.floatValue() * 2.55f);
            }
        });
    }
}
