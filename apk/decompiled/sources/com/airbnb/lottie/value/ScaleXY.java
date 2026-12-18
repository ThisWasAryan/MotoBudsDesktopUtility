package com.airbnb.lottie.value;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ScaleXY {
    public float a;
    public float b;

    public ScaleXY(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }

    public ScaleXY() {
        this(1.0f, 1.0f);
    }
}
