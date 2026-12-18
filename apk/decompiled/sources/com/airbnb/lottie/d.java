package com.airbnb.lottie;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements LottieDrawable.LazyCompositionTask {
    public final /* synthetic */ LottieDrawable a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ d(LottieDrawable lottieDrawable, int i, int i2) {
        this.a = lottieDrawable;
        this.b = i;
        this.c = i2;
    }

    @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
    public final void run() {
        int i = LottieDrawable.P;
        LottieDrawable lottieDrawable = this.a;
        LottieComposition lottieComposition = lottieDrawable.f;
        int i2 = this.b;
        int i3 = this.c;
        if (lottieComposition == null) {
            lottieDrawable.l.add(new d(lottieDrawable, i2, i3));
        } else {
            lottieDrawable.g.k(i2, i3 + 0.99f);
        }
    }
}
