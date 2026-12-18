package com.airbnb.lottie.animation.content;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.RoundedCorners;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.model.layer.BaseLayer;
import defpackage.e3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class RoundedCornersContent implements ShapeModifierContent, BaseKeyframeAnimation.AnimationListener {
    public final LottieDrawable a;
    public final BaseKeyframeAnimation b;
    public ShapeData c;

    public RoundedCornersContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, RoundedCorners roundedCorners) {
        this.a = lottieDrawable;
        BaseKeyframeAnimation baseKeyframeAnimationA = roundedCorners.a.a();
        this.b = baseKeyframeAnimationA;
        baseLayer.g(baseKeyframeAnimationA);
        baseKeyframeAnimationA.a(this);
    }

    public static int c(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i3 * i2 != i) {
            i3--;
        }
        return i - (i3 * i2);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void a() {
        this.a.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.ShapeModifierContent
    public final ShapeData d(ShapeData shapeData) {
        int i;
        ShapeData shapeData2 = shapeData;
        ArrayList arrayList = shapeData2.a;
        if (arrayList.size() > 2) {
            float fFloatValue = ((Float) this.b.f()).floatValue();
            if (fFloatValue != 0.0f) {
                ArrayList arrayList2 = shapeData2.a;
                boolean z = shapeData2.c;
                boolean z2 = true;
                int size = arrayList2.size() - 1;
                boolean z3 = false;
                int i2 = 0;
                while (size >= 0) {
                    CubicCurveData cubicCurveData = (CubicCurveData) arrayList2.get(size);
                    CubicCurveData cubicCurveData2 = (CubicCurveData) arrayList2.get(c(size - 1, arrayList2.size()));
                    PointF pointF = (size != 0 || z) ? cubicCurveData2.c : shapeData2.b;
                    i2 = (((size != 0 || z) ? cubicCurveData2.b : pointF).equals(pointF) && cubicCurveData.a.equals(pointF) && !(!shapeData2.c && size == 0 && size == arrayList2.size() - 1)) ? i2 + 2 : i2 + 1;
                    size--;
                }
                ShapeData shapeData3 = this.c;
                if (shapeData3 == null || shapeData3.a.size() != i2) {
                    ArrayList arrayList3 = new ArrayList(i2);
                    for (int i3 = 0; i3 < i2; i3++) {
                        arrayList3.add(new CubicCurveData());
                    }
                    this.c = new ShapeData(new PointF(0.0f, 0.0f), false, arrayList3);
                }
                ShapeData shapeData4 = this.c;
                shapeData4.c = z;
                PointF pointF2 = shapeData2.b;
                shapeData4.a(pointF2.x, pointF2.y);
                ArrayList arrayList4 = shapeData4.a;
                boolean z4 = shapeData2.c;
                int i4 = 0;
                int i5 = 0;
                while (i4 < arrayList.size()) {
                    CubicCurveData cubicCurveData3 = (CubicCurveData) arrayList.get(i4);
                    CubicCurveData cubicCurveData4 = (CubicCurveData) arrayList.get(c(i4 - 1, arrayList.size()));
                    CubicCurveData cubicCurveData5 = (CubicCurveData) arrayList.get(c(i4 - 2, arrayList.size()));
                    PointF pointF3 = (i4 != 0 || z4) ? cubicCurveData4.c : shapeData2.b;
                    PointF pointF4 = (i4 != 0 || z4) ? cubicCurveData4.b : pointF3;
                    PointF pointF5 = cubicCurveData3.a;
                    PointF pointF6 = cubicCurveData3.c;
                    PointF pointF7 = cubicCurveData5.c;
                    boolean z5 = z2;
                    boolean z6 = (!shapeData2.c && i4 == 0 && i4 == arrayList.size() + (-1)) ? z5 : z3;
                    if (pointF4.equals(pointF3) && pointF5.equals(pointF3) && !z6) {
                        float f = pointF3.x;
                        float f2 = f - pointF7.x;
                        float f3 = pointF3.y;
                        float f4 = f3 - pointF7.y;
                        float f5 = pointF6.x - f;
                        float f6 = pointF6.y - f3;
                        i = i4;
                        float fHypot = (float) Math.hypot(f2, f4);
                        float fHypot2 = (float) Math.hypot(f5, f6);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f7 = pointF3.x;
                        float fA = e3.a(pointF7.x, f7, fMin, f7);
                        float f8 = pointF3.y;
                        float fA2 = e3.a(pointF7.y, f8, fMin, f8);
                        float fA3 = e3.a(pointF6.x, f7, fMin2, f7);
                        float fA4 = e3.a(pointF6.y, f8, fMin2, f8);
                        float f9 = fA - ((fA - f7) * 0.5519f);
                        float f10 = fA2 - ((fA2 - f8) * 0.5519f);
                        float f11 = fA3 - ((fA3 - f7) * 0.5519f);
                        float f12 = fA4 - ((fA4 - f8) * 0.5519f);
                        CubicCurveData cubicCurveData6 = (CubicCurveData) arrayList4.get(c(i5 - 1, arrayList4.size()));
                        CubicCurveData cubicCurveData7 = (CubicCurveData) arrayList4.get(i5);
                        cubicCurveData6.b.set(fA, fA2);
                        cubicCurveData6.c.set(fA, fA2);
                        if (i == 0) {
                            shapeData4.a(fA, fA2);
                        }
                        cubicCurveData7.a.set(f9, f10);
                        CubicCurveData cubicCurveData8 = (CubicCurveData) arrayList4.get(i5 + 1);
                        cubicCurveData7.b.set(f11, f12);
                        cubicCurveData7.c.set(fA3, fA4);
                        cubicCurveData8.a.set(fA3, fA4);
                        i5 += 2;
                    } else {
                        i = i4;
                        CubicCurveData cubicCurveData9 = (CubicCurveData) arrayList4.get(c(i5 - 1, arrayList4.size()));
                        CubicCurveData cubicCurveData10 = (CubicCurveData) arrayList4.get(i5);
                        PointF pointF8 = cubicCurveData4.c;
                        cubicCurveData9.b.set(pointF8.x, pointF8.y);
                        PointF pointF9 = cubicCurveData4.c;
                        cubicCurveData9.c.set(pointF9.x, pointF9.y);
                        cubicCurveData10.a.set(pointF6.x, pointF6.y);
                        i5++;
                    }
                    i4 = i + 1;
                    z4 = z4;
                    shapeData2 = shapeData;
                    arrayList = arrayList;
                    z2 = z5;
                    z3 = false;
                }
                return shapeData4;
            }
        }
        return shapeData2;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public final void b(List list, List list2) {
    }
}
