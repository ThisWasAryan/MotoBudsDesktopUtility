package com.airbnb.lottie.value;

import com.airbnb.lottie.SimpleColorFilter;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LottieValueCallback<T> {
    public final LottieFrameInfo a;
    public final SimpleColorFilter b;

    public LottieValueCallback() {
        this.a = new LottieFrameInfo();
        this.b = null;
    }

    public Object a(LottieFrameInfo lottieFrameInfo) {
        return this.b;
    }

    public final Object b(float f, float f2, Object obj, Object obj2, float f3, float f4, float f5) {
        LottieFrameInfo lottieFrameInfo = this.a;
        lottieFrameInfo.a = f;
        lottieFrameInfo.b = f2;
        lottieFrameInfo.c = obj;
        lottieFrameInfo.d = obj2;
        lottieFrameInfo.e = f3;
        lottieFrameInfo.f = f4;
        lottieFrameInfo.g = f5;
        return a(lottieFrameInfo);
    }

    public LottieValueCallback(SimpleColorFilter simpleColorFilter) {
        this.a = new LottieFrameInfo();
        this.b = simpleColorFilter;
    }
}
