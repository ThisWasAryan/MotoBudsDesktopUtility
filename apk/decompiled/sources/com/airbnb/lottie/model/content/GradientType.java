package com.airbnb.lottie.model.content;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class GradientType {
    public static final GradientType f;
    public static final GradientType g;
    public static final /* synthetic */ GradientType[] h;

    static {
        GradientType gradientType = new GradientType("LINEAR", 0);
        f = gradientType;
        GradientType gradientType2 = new GradientType("RADIAL", 1);
        g = gradientType2;
        h = new GradientType[]{gradientType, gradientType2};
    }

    public static GradientType valueOf(String str) {
        return (GradientType) Enum.valueOf(GradientType.class, str);
    }

    public static GradientType[] values() {
        return (GradientType[]) h.clone();
    }
}
