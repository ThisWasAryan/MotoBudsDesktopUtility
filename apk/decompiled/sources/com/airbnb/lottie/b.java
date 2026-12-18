package com.airbnb.lottie;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements LottieDrawable.LazyCompositionTask {
    public final /* synthetic */ int a;
    public final /* synthetic */ LottieDrawable b;
    public final /* synthetic */ String c;

    public /* synthetic */ b(LottieDrawable lottieDrawable, String str, int i) {
        this.a = i;
        this.b = lottieDrawable;
        this.c = str;
    }

    @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
    public final void run() {
        int i = this.a;
        String str = this.c;
        LottieDrawable lottieDrawable = this.b;
        switch (i) {
            case 0:
                int i2 = LottieDrawable.P;
                lottieDrawable.o(str);
                break;
            case 1:
                int i3 = LottieDrawable.P;
                lottieDrawable.n(str);
                break;
            default:
                int i4 = LottieDrawable.P;
                lottieDrawable.q(str);
                break;
        }
    }
}
