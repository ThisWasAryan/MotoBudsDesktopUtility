package com.airbnb.lottie;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements LottieDrawable.LazyCompositionTask {
    public final /* synthetic */ int a;
    public final /* synthetic */ LottieDrawable b;

    public /* synthetic */ f(LottieDrawable lottieDrawable, int i) {
        this.a = i;
        this.b = lottieDrawable;
    }

    @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
    public final void run() {
        int i = this.a;
        LottieDrawable lottieDrawable = this.b;
        switch (i) {
            case 0:
                int i2 = LottieDrawable.P;
                lottieDrawable.k();
                break;
            default:
                int i3 = LottieDrawable.P;
                lottieDrawable.i();
                break;
        }
    }
}
