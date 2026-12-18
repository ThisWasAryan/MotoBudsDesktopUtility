package com.airbnb.lottie;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements LottieDrawable.LazyCompositionTask {
    public final /* synthetic */ int a;
    public final /* synthetic */ LottieDrawable b;
    public final /* synthetic */ int c;

    public /* synthetic */ g(LottieDrawable lottieDrawable, int i, int i2) {
        this.a = i2;
        this.b = lottieDrawable;
        this.c = i;
    }

    @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
    public final void run() {
        int i = this.a;
        int i2 = this.c;
        LottieDrawable lottieDrawable = this.b;
        switch (i) {
            case 0:
                int i3 = LottieDrawable.P;
                lottieDrawable.l(i2);
                break;
            case 1:
                int i4 = LottieDrawable.P;
                lottieDrawable.m(i2);
                break;
            default:
                int i5 = LottieDrawable.P;
                lottieDrawable.p(i2);
                break;
        }
    }
}
