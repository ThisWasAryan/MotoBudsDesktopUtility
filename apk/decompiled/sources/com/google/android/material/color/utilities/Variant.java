package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class Variant {
    public static final /* synthetic */ Variant[] f = {new Variant("MONOCHROME", 0), new Variant("NEUTRAL", 1), new Variant("TONAL_SPOT", 2), new Variant("VIBRANT", 3), new Variant("EXPRESSIVE", 4), new Variant("FIDELITY", 5), new Variant("CONTENT", 6), new Variant("RAINBOW", 7), new Variant("FRUIT_SALAD", 8)};

    /* JADX INFO: Fake field, exist only in values array */
    Variant EF5;

    public static Variant valueOf(String str) {
        return (Variant) Enum.valueOf(Variant.class, str);
    }

    public static Variant[] values() {
        return (Variant[]) f.clone();
    }
}
