package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class TrimPathContent implements Content, BaseKeyframeAnimation.AnimationListener {
    public final boolean a;
    public final ArrayList b = new ArrayList();
    public final ShapeTrimPath.Type c;
    public final FloatKeyframeAnimation d;
    public final FloatKeyframeAnimation e;
    public final FloatKeyframeAnimation f;

    public TrimPathContent(BaseLayer baseLayer, ShapeTrimPath shapeTrimPath) {
        this.a = shapeTrimPath.e;
        this.c = shapeTrimPath.a;
        BaseKeyframeAnimation baseKeyframeAnimationA = shapeTrimPath.b.a();
        this.d = (FloatKeyframeAnimation) baseKeyframeAnimationA;
        BaseKeyframeAnimation baseKeyframeAnimationA2 = shapeTrimPath.c.a();
        this.e = (FloatKeyframeAnimation) baseKeyframeAnimationA2;
        BaseKeyframeAnimation baseKeyframeAnimationA3 = shapeTrimPath.d.a();
        this.f = (FloatKeyframeAnimation) baseKeyframeAnimationA3;
        baseLayer.g(baseKeyframeAnimationA);
        baseLayer.g(baseKeyframeAnimationA2);
        baseLayer.g(baseKeyframeAnimationA3);
        baseKeyframeAnimationA.a(this);
        baseKeyframeAnimationA2.a(this);
        baseKeyframeAnimationA3.a(this);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            ((BaseKeyframeAnimation.AnimationListener) arrayList.get(i)).a();
            i++;
        }
    }

    public final void c(BaseKeyframeAnimation.AnimationListener animationListener) {
        this.b.add(animationListener);
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public final void b(List list, List list2) {
    }
}
