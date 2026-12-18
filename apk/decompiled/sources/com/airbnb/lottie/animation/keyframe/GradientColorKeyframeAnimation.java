package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.utils.GammaEvaluator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import defpackage.j;
import defpackage.wa;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class GradientColorKeyframeAnimation extends KeyframeAnimation<GradientColor> {
    public final GradientColor i;

    public GradientColorKeyframeAnimation(List list) {
        super(list);
        GradientColor gradientColor = (GradientColor) ((Keyframe) list.get(0)).b;
        int length = gradientColor != null ? gradientColor.b.length : 0;
        this.i = new GradientColor(new float[length], new int[length]);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object g(Keyframe keyframe, float f) {
        GradientColor gradientColor = (GradientColor) keyframe.b;
        GradientColor gradientColor2 = (GradientColor) keyframe.c;
        GradientColor gradientColor3 = this.i;
        gradientColor3.getClass();
        int[] iArr = gradientColor.b;
        int length = iArr.length;
        int[] iArr2 = gradientColor2.b;
        if (length != iArr2.length) {
            StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb.append(iArr.length);
            sb.append(" vs ");
            j.x(wa.g(sb, iArr2.length, ")"));
            return null;
        }
        for (int i = 0; i < iArr.length; i++) {
            gradientColor3.a[i] = MiscUtils.d(gradientColor.a[i], gradientColor2.a[i], f);
            gradientColor3.b[i] = GammaEvaluator.c(f, iArr[i], iArr2[i]);
        }
        return gradientColor3;
    }
}
