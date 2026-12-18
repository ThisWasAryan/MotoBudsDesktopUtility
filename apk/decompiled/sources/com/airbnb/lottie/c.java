package com.airbnb.lottie;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements LottieDrawable.LazyCompositionTask {
    public final /* synthetic */ int a;
    public final /* synthetic */ LottieDrawable b;
    public final /* synthetic */ float c;

    public /* synthetic */ c(LottieDrawable lottieDrawable, float f, int i) {
        this.a = i;
        this.b = lottieDrawable;
        this.c = f;
    }

    @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
    public final void run() {
        int i = this.a;
        float f = this.c;
        LottieDrawable lottieDrawable = this.b;
        switch (i) {
            case 0:
                int i2 = LottieDrawable.P;
                LottieComposition lottieComposition = lottieDrawable.f;
                if (lottieComposition != null) {
                    lottieDrawable.m((int) MiscUtils.d(lottieComposition.k, lottieComposition.l, f));
                } else {
                    lottieDrawable.l.add(new c(lottieDrawable, f, 0));
                }
                break;
            case 1:
                int i3 = LottieDrawable.P;
                LottieComposition lottieComposition2 = lottieDrawable.f;
                if (lottieComposition2 != null) {
                    lottieDrawable.p((int) MiscUtils.d(lottieComposition2.k, lottieComposition2.l, f));
                } else {
                    lottieDrawable.l.add(new c(lottieDrawable, f, 1));
                }
                break;
            default:
                int i4 = LottieDrawable.P;
                lottieDrawable.r(f);
                break;
        }
    }
}
