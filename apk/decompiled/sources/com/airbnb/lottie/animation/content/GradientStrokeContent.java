package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.GradientColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PointKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class GradientStrokeContent extends BaseStrokeContent {
    public final PointKeyframeAnimation A;
    public ValueCallbackKeyframeAnimation B;
    public final String r;
    public final boolean s;
    public final LongSparseArray t;
    public final LongSparseArray u;
    public final RectF v;
    public final GradientType w;
    public final int x;
    public final GradientColorKeyframeAnimation y;
    public final PointKeyframeAnimation z;

    /* JADX WARN: Illegal instructions before constructor call */
    public GradientStrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientStroke gradientStroke) {
        Paint.Join join;
        Paint.Join join2;
        int iOrdinal = gradientStroke.h.ordinal();
        Paint.Cap cap = iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iOrdinal2 = gradientStroke.i.ordinal();
        if (iOrdinal2 == 0) {
            join = Paint.Join.MITER;
        } else {
            if (iOrdinal2 != 1) {
                if (iOrdinal2 != 2) {
                    join2 = null;
                } else {
                    join = Paint.Join.BEVEL;
                }
                super(lottieDrawable, baseLayer, cap, join2, gradientStroke.j, gradientStroke.d, gradientStroke.g, gradientStroke.k, gradientStroke.l);
                this.t = new LongSparseArray((Object) null);
                this.u = new LongSparseArray((Object) null);
                this.v = new RectF();
                this.r = gradientStroke.a;
                this.w = gradientStroke.b;
                this.s = gradientStroke.m;
                this.x = (int) (lottieDrawable.f.b() / 32.0f);
                BaseKeyframeAnimation baseKeyframeAnimationA = gradientStroke.c.a();
                this.y = (GradientColorKeyframeAnimation) baseKeyframeAnimationA;
                baseKeyframeAnimationA.a(this);
                baseLayer.g(baseKeyframeAnimationA);
                BaseKeyframeAnimation baseKeyframeAnimationA2 = gradientStroke.e.a();
                this.z = (PointKeyframeAnimation) baseKeyframeAnimationA2;
                baseKeyframeAnimationA2.a(this);
                baseLayer.g(baseKeyframeAnimationA2);
                BaseKeyframeAnimation baseKeyframeAnimationA3 = gradientStroke.f.a();
                this.A = (PointKeyframeAnimation) baseKeyframeAnimationA3;
                baseKeyframeAnimationA3.a(this);
                baseLayer.g(baseKeyframeAnimationA3);
            }
            join = Paint.Join.ROUND;
        }
        join2 = join;
        super(lottieDrawable, baseLayer, cap, join2, gradientStroke.j, gradientStroke.d, gradientStroke.g, gradientStroke.k, gradientStroke.l);
        this.t = new LongSparseArray((Object) null);
        this.u = new LongSparseArray((Object) null);
        this.v = new RectF();
        this.r = gradientStroke.a;
        this.w = gradientStroke.b;
        this.s = gradientStroke.m;
        this.x = (int) (lottieDrawable.f.b() / 32.0f);
        BaseKeyframeAnimation baseKeyframeAnimationA4 = gradientStroke.c.a();
        this.y = (GradientColorKeyframeAnimation) baseKeyframeAnimationA4;
        baseKeyframeAnimationA4.a(this);
        baseLayer.g(baseKeyframeAnimationA4);
        BaseKeyframeAnimation baseKeyframeAnimationA5 = gradientStroke.e.a();
        this.z = (PointKeyframeAnimation) baseKeyframeAnimationA5;
        baseKeyframeAnimationA5.a(this);
        baseLayer.g(baseKeyframeAnimationA5);
        BaseKeyframeAnimation baseKeyframeAnimationA6 = gradientStroke.f.a();
        this.A = (PointKeyframeAnimation) baseKeyframeAnimationA6;
        baseKeyframeAnimationA6.a(this);
        baseLayer.g(baseKeyframeAnimationA6);
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.model.KeyPathElement
    public final void f(LottieValueCallback lottieValueCallback, Object obj) {
        super.f(lottieValueCallback, obj);
        if (obj == LottieProperty.G) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.B;
            BaseLayer baseLayer = this.f;
            if (valueCallbackKeyframeAnimation != null) {
                baseLayer.p(valueCallbackKeyframeAnimation);
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.B = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.a(this);
            baseLayer.g(this.B);
        }
    }

    public final int[] g(int[] iArr) {
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.B;
        if (valueCallbackKeyframeAnimation != null) {
            Integer[] numArr = (Integer[]) valueCallbackKeyframeAnimation.f();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public final String getName() {
        return this.r;
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.animation.content.DrawingContent
    public final void h(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        Shader radialGradient;
        if (this.s) {
            return;
        }
        e(this.v, matrix, false);
        GradientType gradientType = this.w;
        GradientType gradientType2 = GradientType.f;
        GradientColorKeyframeAnimation gradientColorKeyframeAnimation = this.y;
        PointKeyframeAnimation pointKeyframeAnimation = this.A;
        PointKeyframeAnimation pointKeyframeAnimation2 = this.z;
        if (gradientType == gradientType2) {
            long jI = i();
            LongSparseArray longSparseArray = this.t;
            shader = (LinearGradient) longSparseArray.c(jI);
            if (shader == null) {
                PointF pointF = (PointF) pointKeyframeAnimation2.f();
                PointF pointF2 = (PointF) pointKeyframeAnimation.f();
                GradientColor gradientColor = (GradientColor) gradientColorKeyframeAnimation.f();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, g(gradientColor.b), gradientColor.a, Shader.TileMode.CLAMP);
                longSparseArray.j(jI, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jI2 = i();
            LongSparseArray longSparseArray2 = this.u;
            shader = (RadialGradient) longSparseArray2.c(jI2);
            if (shader == null) {
                PointF pointF3 = (PointF) pointKeyframeAnimation2.f();
                PointF pointF4 = (PointF) pointKeyframeAnimation.f();
                GradientColor gradientColor2 = (GradientColor) gradientColorKeyframeAnimation.f();
                int[] iArrG = g(gradientColor2.b);
                float[] fArr = gradientColor2.a;
                float f = pointF3.x;
                float f2 = pointF3.y;
                radialGradient = new RadialGradient(f, f2, (float) Math.hypot(pointF4.x - f, pointF4.y - f2), iArrG, fArr, Shader.TileMode.CLAMP);
                longSparseArray2.j(jI2, radialGradient);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        this.i.setShader(shader);
        super.h(canvas, matrix, i);
    }

    public final int i() {
        float f = this.z.d;
        float f2 = this.x;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.A.d * f2);
        int iRound3 = Math.round(this.y.d * f2);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
