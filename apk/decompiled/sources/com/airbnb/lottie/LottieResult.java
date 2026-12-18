package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class LottieResult<V> {
    public final Object a;
    public final Throwable b;

    public LottieResult(Object obj) {
        this.a = obj;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LottieResult)) {
            return false;
        }
        LottieResult lottieResult = (LottieResult) obj;
        Object obj2 = this.a;
        if (obj2 != null && obj2.equals(lottieResult.a)) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || lottieResult.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public LottieResult(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
